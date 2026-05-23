package com.qiyoule.auth.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qiyoule.auth.domain.entity.DataRelation;
import com.qiyoule.auth.domain.entity.MenuPermission;
import com.qiyoule.auth.domain.entity.RoleMenuPermissionRelation;
import com.qiyoule.auth.domain.entity.UserRoleRelation;
import com.qiyoule.auth.domain.query.DataRelationQuery;
import com.qiyoule.auth.domain.query.MenuPermissionQuery;
import com.qiyoule.auth.emuns.DataRelationEnum;
import com.qiyoule.common.core.enums.StatusCommonEnum;
import com.qiyoule.common.core.util.AssertUtil;
import com.qiyoule.common.core.util.EntityUtil;
import com.qiyoule.common.core.util.SimpleLockerUtil;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.web.helper.DataPedigreeHelper;
import com.qiyoule.auth.mapper.MenuPermissionMapper;
import com.qiyoule.auth.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import com.qiyoule.orm.mysql.helper.MybatisPlusHelper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.locks.Lock;

/**
 * <p>
 * 服务实现类
 * </p>
 *
 * @author auth
 * @since 2022-12-12
 */
@Service
public class MenuPermissionServiceImpl extends ServiceImpl<MenuPermissionMapper, MenuPermission> implements MenuPermissionService {
    @Lazy
    @Autowired
    private RoleMenuPermissionRelationService roleMenuPermissionRelationService;

    @Lazy
    @Autowired
    private UserRoleRelationService userRoleRelationService;

    @Lazy
    @Autowired
    private UserPermissionRelationService userPermissionRelationService;

    @Lazy
    @Autowired
    private DataRelationService dataRelationService;

    @Override
    public MenuPermission addOne(MenuPermissionQuery query) {
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        MenuPermission menu = BeanUtil.copyProperties(query, MenuPermission.class);
        menu.setUid(IdUtil.simpleUUID()).setCreatedTime(LocalDateTime.now());
        menu.setCreatorName(clientInfo.getNickname()).setCreatorId(clientInfo.getId().toString());
        if(StrUtil.isNotBlank(query.getParentId())) {
            Lock lock = SimpleLockerUtil.getLocker(query.getParentId() , MenuPermission.class.getSimpleName());
            lock.lock();
            try {
                //设置级联信息
                DataPedigreeHelper.initCascadeField(menu, query.getParentId(), this::getOneByUid, this::getLastFormNextChildrenByUid);
            }finally {
                lock.unlock();
            }
        }else{
            //设置级联信息
            DataPedigreeHelper.initCascadeField(menu, query.getParentId(), this::getOneByUid, this::getLastFormNextChildrenByUid);
        }
        //持久化
        this.save(menu);
        return menu;

    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeByUid(String uid) {
        MenuPermission menu = this.getOneByUid(uid);
        AssertUtil.isNotNull(menu, ServiceRuntimeException.instance(ApiCodeHelper.USER.A0004()));
        //自身及其子数据
        LambdaQueryWrapper<MenuPermission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MenuPermission::getFamilyId, menu.getFamilyId());
        queryWrapper.likeRight(MenuPermission::getPedigree, menu.getPedigree());
        List<MenuPermission> list = this.list(queryWrapper);
        List<String> menuUids = EntityUtil.extractProperty(list, MenuPermission::getUid);
        //删除关联
        this.roleMenuPermissionRelationService.removeInMenuPermissionUids(menuUids);
        this.userPermissionRelationService.removeByPermissionIds(menuUids);
        this.dataRelationService.removeByRelationIds(menuUids);
        //删除自身及其子数据
        this.remove(queryWrapper);

    }

    @Override
    public void updateByUid(String uid, MenuPermissionQuery query) {
        MenuPermission old = this.getOneByUid(uid);
        AssertUtil.isNotNull(old, ServiceRuntimeException.instance(ApiCodeHelper.USER.A0004()));
        //不可更新字段
        query.setDataGroup(null).setParentId(null);
        //更新
        MenuPermission menu = BeanUtil.copyProperties(query, MenuPermission.class);
        this.update(menu, new LambdaQueryWrapper<MenuPermission>().eq(MenuPermission::getUid, uid));
    }

    @Override
    public MenuPermission getOneByUid(String uid) {
        return this.getOne(new LambdaQueryWrapper<MenuPermission>().eq(MenuPermission::getUid, uid));
    }

    @Override
    public MenuPermission getLastFormNextChildrenByUid(String uid) {
        LambdaQueryWrapper<MenuPermission> queryWrapper = new LambdaQueryWrapper<>();
        queryWrapper.eq(MenuPermission::getParentId ,uid).orderByDesc(MenuPermission::getId).last("LIMIT 1");
        return getOne(queryWrapper);
    }

    @Override
    public PageInfo<MenuPermission> getPage(MenuPermissionQuery query) {
        //分页
        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        return new PageInfo<>(this.getList(query));
    }

    @Override
    public List<MenuPermission> getList(MenuPermissionQuery query) {
        return this.list(this.createBaseWrapper(query));
    }

    @Override
    public List<MenuPermission> getListChildren(String parentId ,MenuPermissionQuery query) {
        query.setParentId(parentId);
        return this.list(checkAndGetQueryNextWrapper(query));
    }

    @Override
    public PageInfo<MenuPermission> getPageChildren(String parentId ,MenuPermissionQuery query) {
        query.setParentId(parentId);
        LambdaQueryWrapper<MenuPermission> queryWrapper = checkAndGetQueryNextWrapper(query);
        //分页
        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        return new PageInfo<>(this.list(queryWrapper));
    }

    @Override
    public List<MenuPermission> getListNextChildren(String parentId ,MenuPermissionQuery query) {
        query.setParentId(parentId);
        LambdaQueryWrapper<MenuPermission> queryWrapper = this.createBaseWrapper(query);
        //没有上级菜单就查询顶层数据
        if (query == null || StrUtil.isBlank(query.getParentId())) {
            queryWrapper.and(andWrapper -> {
                andWrapper.isNull(MenuPermission::getParentId).or().eq(MenuPermission::getParentId, "");
            });
        }
        return this.list(queryWrapper);
    }

    @Override
    public PageInfo<MenuPermission> getPageNextChildren(String parentId ,MenuPermissionQuery query) {
        query.setParentId(parentId);
        //分页
        PageHelper.startPage(query.getPageNum(), query.getPageSize());
        return new PageInfo<>(this.getListNextChildren(parentId,query));
    }

    @Override
    public List<MenuPermission> getRelationListByUserUid(String userUid, MenuPermissionQuery query) {
        //只能查询启用状态的
        query.setStatus(StatusCommonEnum.enabled.getValue());

        List<UserRoleRelation> userRoleRelationList = this.userRoleRelationService.getListByUserUid(userUid);
        if(CollectionUtil.isEmpty(userRoleRelationList)){
            return Collections.emptyList();
        }
        List<String> roleUids = EntityUtil.extractProperty(userRoleRelationList ,UserRoleRelation::getRoleUid);
        return getListByRoleUid(roleUids);
    }

    @Override
    public List<MenuPermission> getVisibleByUserUid(String userUid, MenuPermissionQuery query) {
        DataRelationQuery dataRelationQuery = new DataRelationQuery().setHostId(userUid).setType(DataRelationEnum.userMenuPermissionShare.getValue());
        List<DataRelation> dataRelationList = this.dataRelationService.getList(dataRelationQuery);
        List<String> relationMenuPermissionUids = EntityUtil.extractProperty(dataRelationList ,DataRelation::getRelationId);
        query.setStatus(StatusCommonEnum.enabled.getValue());
        LambdaQueryWrapper<MenuPermission> queryWrapper = createBaseWrapper(query);
        queryWrapper.in(CollectionUtil.isNotEmpty(relationMenuPermissionUids) ,MenuPermission::getUid ,relationMenuPermissionUids).or().eq(MenuPermission::getCreatorId ,ClientContextHelper.getClientInfo().getId().toString());
        return list(queryWrapper);
    }

    @Override
    public List<MenuPermission> getListByRoleUid(List<String> roleUids) {
        List<RoleMenuPermissionRelation> roleMenuPermissionRelationList = this.roleMenuPermissionRelationService.getListInRoleUid(roleUids);
        if (CollectionUtil.isEmpty(roleMenuPermissionRelationList)) {
            return Collections.emptyList();
        }
        List<String> menuUidList = EntityUtil.extractProperty(roleMenuPermissionRelationList, RoleMenuPermissionRelation::getMenuPermissionUid);
        return this.list(new LambdaQueryWrapper<MenuPermission>().in(MenuPermission::getUid, menuUidList));
    }

    @Override
    public void resetPedigree(List<MenuPermission> menuList) {
        this.updateBatchById(menuList);
    }

    @Override
    public List<MenuPermission> getListByUids(List<String> menuPermissionUids) {
        return this.list(new LambdaQueryWrapper<MenuPermission>().in(MenuPermission::getUid, menuPermissionUids));
    }

    @Override
    public void resetUserRelationShare(String userUid, List<String> menuPermissionUids) {
        this.dataRelationService.reset(DataRelationEnum.userMenuPermissionShare.getValue() ,userUid ,menuPermissionUids);
    }

    /**
     * 封装查询下级数据条件
     * @param query
     * @return
     */
    private LambdaQueryWrapper<MenuPermission> checkAndGetQueryNextWrapper(MenuPermissionQuery query){
        if (query == null || StrUtil.isBlank(query.getParentId())) {
            ServiceRuntimeException.throw0(ApiCodeHelper.USER.A0004());
        }
        MenuPermission parent = this.getOneByUid(query.getParentId());
        AssertUtil.isNotNull(parent, ServiceRuntimeException.instance(ApiCodeHelper.USER.A0004()));
        LambdaQueryWrapper<MenuPermission> queryWrapper = this.createBaseWrapper(query);
        queryWrapper.eq(MenuPermission::getFamilyId, parent.getFamilyId());
        queryWrapper.likeRight(MenuPermission::getPedigree, parent.getPedigree())
                .ne(MenuPermission::getPedigree, parent.getPedigree());
        return queryWrapper;
    }

    private LambdaQueryWrapper<MenuPermission> createBaseWrapper(MenuPermissionQuery query) {
        LambdaQueryWrapper<MenuPermission> queryWrapper = new LambdaQueryWrapper<>();
        //排序
        if (query != null && CollectionUtil.isNotEmpty(query.getSorts())) {
            //自定义排序
            MybatisPlusHelper.orderAndIgnoreError(MenuPermission.class, queryWrapper, query.getSorts());
        } else {
            //默认排序
            queryWrapper.orderByDesc(MenuPermission::getSort, MenuPermission::getCreatedTime);
            queryWrapper.orderByAsc(MenuPermission::getFamilyId, MenuPermission::getDataGroup, MenuPermission::getDataMark, MenuPermission::getGeneration);

        }
        if (query != null) {
            //右模糊
            MybatisPlusHelper.likeRightIncloude(MenuPermission.class, queryWrapper, query, MenuPermission::getMenu, MenuPermission::getName);
            //等值
            MybatisPlusHelper.eqIncloude(MenuPermission.class, queryWrapper, query
                    , MenuPermission::getStatus, MenuPermission::getDataGroup, MenuPermission::getDataMark, MenuPermission::getParentId);
        }

        return queryWrapper;
    }
}
