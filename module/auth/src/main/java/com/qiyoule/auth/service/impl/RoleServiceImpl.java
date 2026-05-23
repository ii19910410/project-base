package com.qiyoule.auth.service.impl;

import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.baomidou.mybatisplus.core.conditions.query.LambdaQueryWrapper;
import com.qiyoule.auth.domain.entity.DataRelation;
import com.qiyoule.auth.domain.entity.MenuPermission;
import com.qiyoule.auth.domain.entity.Role;
import com.qiyoule.auth.domain.entity.UserRoleRelation;
import com.qiyoule.auth.domain.query.DataRelationQuery;
import com.qiyoule.auth.domain.query.RoleQuery;
import com.qiyoule.auth.emuns.DataRelationEnum;
import com.qiyoule.common.core.util.AssertUtil;
import com.qiyoule.common.core.util.EntityUtil;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.orm.mysql.helper.MybatisPlusHelper;
import com.qiyoule.auth.mapper.RoleMapper;
import com.qiyoule.auth.service.*;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.error.ServiceRuntimeException;
import com.github.pagehelper.PageHelper;
import com.github.pagehelper.PageInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.*;

/**
 * <p>
 *  服务实现类
 * </p>
 *
 * @author auth
 * @since 2022-12-12
 */
@Service
public class RoleServiceImpl extends ServiceImpl<RoleMapper, Role> implements RoleService {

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
    private MenuPermissionService menuPermissionService;
    @Lazy
    @Autowired
    private DataRelationService dataRelationService;

    @Override
    public Role addOne(RoleQuery query) {
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        Role news = BeanUtil.copyProperties(query, Role.class);
        news.setUid(IdUtil.simpleUUID());
        news.setCreatorId(clientInfo.getId().toString()).setCreatorName(clientInfo.getNickname()).setCreatedTime(LocalDateTime.now());
        this.save(news);
        return news;
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void removeByUid(String uid) {
        Role role = this.getOneByUid(uid);
        if(role == null){
            return;
        }
        //删除角色与用户关联关系
        this.userRoleRelationService.removeByRoleUid(uid);
        //删除角色与菜单的关联数据
        this.roleMenuPermissionRelationService.removeByRoleUid(uid);
        //删除依赖角色的用户和权限的关联数据
        this.userPermissionRelationService.removeByRoleUid(uid);
        //删除用户与角色的分享关联数据
        this.dataRelationService.removeByRelationIds(Arrays.asList(uid));
        //删除自身
        this.remove(new LambdaQueryWrapper<Role>().eq(Role::getUid ,uid));
    }

    @Override
    public void updateByUid(String uid, RoleQuery query) {
        Role old = this.getOneByUid(uid);
        AssertUtil.isNotNull(old ,ServiceRuntimeException.instance(ApiCodeHelper.USER.A0004()));
        Role role = BeanUtil.copyProperties(query , Role.class);
        this.update(role ,new LambdaQueryWrapper<Role>().eq(Role::getUid ,uid));
    }

    @Override
    public Role getOneByUid(String uid) {
        return this.getOne(new LambdaQueryWrapper<Role>().eq(Role::getUid ,uid));
    }

    @Override
    public PageInfo<Role> getPage(RoleQuery query) {
        //分页
		PageHelper.startPage(query.getPageNum() ,query.getPageSize());
        List<Role> list = this.getList(query);
        return new PageInfo<>(list);
    }

    @Override
    public List<Role> getList(RoleQuery query) {
        LambdaQueryWrapper<Role> queryWrapper = createBaseWrapper(query);
        return this.list(queryWrapper);
    }

    @Override
    public List<Role> getRelationListByUserUid(String userUid, RoleQuery query) {
        List<UserRoleRelation> userRoleRelationList = this.userRoleRelationService.getListByUserUid(userUid);
        if(CollectionUtil.isEmpty(userRoleRelationList)){
            return Collections.emptyList();
        }
        List<String> roleUidList = EntityUtil.extractProperty(userRoleRelationList ,UserRoleRelation::getRoleUid);
        return this.getListInUids(roleUidList ,query);
    }

    @Override
    public List<Role> getListInUids(List<String> roleUids ,RoleQuery query) {
        LambdaQueryWrapper<Role> queryWrapper = createBaseWrapper(query);
        queryWrapper.in(Role::getUid ,roleUids);
        return this.list(queryWrapper);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public void assignMenuPermissionAndRemoveOld(String roleUid, List<String> menuPermissionUids) {
        this.roleMenuPermissionRelationService.assignAndRemoveOld(roleUid ,menuPermissionUids);
        if(CollectionUtil.isEmpty(menuPermissionUids)){
            return;
        }
        List<MenuPermission> menuPermissionList = this.menuPermissionService.getListByUids(menuPermissionUids);
        List<UserRoleRelation> userRoleRelationList = this.userRoleRelationService.getListByRoleUid(roleUid);
        if(CollectionUtil.isEmpty(userRoleRelationList)){
            return;
        }
        //重构用户和角色的关联
        List<String> userUids = EntityUtil.extractProperty(userRoleRelationList ,UserRoleRelation::getUserUid);
        this.userPermissionRelationService.assignOrRemoveOldByRoleUid(roleUid ,userUids ,menuPermissionList);
    }

    @Override
    public List<Role> getVisibleByUserUid(String userUid, RoleQuery query) {
        DataRelationQuery dataRelationQuery = new DataRelationQuery().setHostId(userUid).setType(DataRelationEnum.userRoleShare.getValue());
        List<DataRelation> dataRelationList = this.dataRelationService.getList(dataRelationQuery);
        List<String> roleUids = EntityUtil.extractProperty(dataRelationList ,DataRelation::getRelationId);
        LambdaQueryWrapper<Role> queryWrapper = createBaseWrapper(query);
        queryWrapper.in(CollectionUtil.isNotEmpty(roleUids) ,Role::getUid ,roleUids).or().eq(Role::getCreatorId ,ClientContextHelper.getClientInfo().getId().toString());
        return list(queryWrapper);
    }

    @Override
    public void resetUserRelationShare(String userUid, List<String> roleUids) {
        this.dataRelationService.reset(DataRelationEnum.userRoleShare.getValue() ,userUid ,roleUids);
    }

    private LambdaQueryWrapper<Role> createBaseWrapper(RoleQuery query) {
        LambdaQueryWrapper<Role> queryWrapper = new LambdaQueryWrapper<>();
        if (query == null) {
            return queryWrapper;
        }
        queryWrapper.likeRight(StrUtil.isNotBlank(query.getName()),Role::getName ,query.getName());
        queryWrapper.likeRight(StrUtil.isNotBlank(query.getNotes()),Role::getNotes ,query.getNotes());
        if(CollectionUtil.isNotEmpty(query.getSorts())){
            //自定义排序
            MybatisPlusHelper.orderAndIgnoreError(Role.class, queryWrapper, query.getSorts());
        }else{
            queryWrapper.orderByDesc(Role::getCreatedTime);
        }
        return queryWrapper;
    }
}
