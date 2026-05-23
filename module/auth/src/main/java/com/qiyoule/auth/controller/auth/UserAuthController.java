package com.qiyoule.auth.controller.auth;

import cn.dev33.satoken.stp.StpUtil;
import cn.hutool.core.bean.BeanUtil;
import cn.hutool.core.collection.CollectionUtil;
import com.qiyoule.auth.domain.entity.User;
import com.qiyoule.auth.domain.query.*;
import com.qiyoule.auth.domain.vo.UserInfoVo;
import com.qiyoule.auth.service.*;
import com.qiyoule.common.core.domain.query.KeysQuery;
import com.qiyoule.common.security.aop.CertificateValid;
import com.qiyoule.common.security.domain.ClientInfo;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.web.aop.RequestSynchronization;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.orm.mysql.helper.PageEnhanceHelper;
import com.qiyoule.common.web.result.Result;
import com.github.pagehelper.PageInfo;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
 * 
 * @author huwei
 * @date 2022/11/11 14:22
 */
@Api(tags="用户接口")
@RestController
@RequestMapping("/auth/user")
public class UserAuthController {

    @Autowired
    private UserService userService;

    @RequestSynchronization
    @ApiOperation(value = "创建用户")
    @PostMapping(value = "/create")
    public Result createUser(@Validated @RequestBody UserQuery query){
        if(BeanUtil.isEmpty(query)){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        User user = this.userService.createUser(query);
        return Result.success(BeanUtil.copyProperties(user , UserInfoVo.class));
    }

    @RequestSynchronization
    @ApiOperation(value = "更新用户的信息")
    @PostMapping(value = "/update/{userUid}")
    public Result updateByUid(@PathVariable String userUid ,@Validated @RequestBody UserQuery query){
        if(BeanUtil.isEmpty(query)){
            return Result.fail(ApiCodeHelper.USER.A0400().getCode() ,"更新数据不能为空");
        }
        this.userService.updateByUid(userUid ,query);
        return Result.success();
    }

    @RequestSynchronization
    @ApiOperation(value = "标记删除")
    @PostMapping(value = "/markDelete/{userUid}")
    public Result markDelete(@PathVariable String userUid){
        this.userService.markDelete(userUid);
        return Result.success();
    }

    @RequestSynchronization
    @ApiOperation(value = "删除用户")
    @PostMapping(value = "/remove/{userUid}")
    public Result remove(@PathVariable String userUid){
        this.userService.removeByUid(userUid);
        return Result.success();
    }

    @ApiOperation(value = "分页获取用户数据")
    @PostMapping(value = "/queryPage")
    public Result queryPage(@Validated @RequestBody UserPageQuery query){
        PageInfo<User> pageInfo = this.userService.getPage(query);
        return Result.success(PageEnhanceHelper.switchPageInfo(pageInfo , UserInfoVo.class));
    }


    @RequestSynchronization
    @ApiOperation(value = "判断用户是否具有相关权限")
    @PostMapping(value = "/authAnd/{userUid}")
    public Result authAndByUserUid(@PathVariable String userUid ,@Validated @RequestBody KeysQuery<String> query){
        if(CollectionUtil.isEmpty(query.getList())){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        boolean b = this.userService.authAnd(userUid,query.getList());
        return Result.success(b);
    }

    @RequestSynchronization
    @ApiOperation(value = "判断用户是否具有相关权限之一")
    @PostMapping(value = "/authOr/{userUid}")
    public Result authOrByUserUid(@PathVariable String userUid ,@Validated @RequestBody KeysQuery<String> query){
        if(CollectionUtil.isEmpty(query.getList())){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        boolean b = this.userService.authOr(userUid,query.getList());
        return Result.success(b);
    }

    @RequestSynchronization
    @ApiOperation(value = "判断用户是否具有相关权限")
    @PostMapping(value = "/authAnd")
    public Result authAnd(@Validated @RequestBody KeysQuery<String> query){
        if(CollectionUtil.isEmpty(query.getList())){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        boolean b = this.userService.authAnd(ClientContextHelper.getClientInfo().getId().toString(),query.getList());
        return Result.success(b);
    }

    @RequestSynchronization
    @ApiOperation(value = "判断用户是否具有相关权限之一")
    @PostMapping(value = "/authOr")
    public Result authOr(@Validated @RequestBody KeysQuery<String> query){
        if(CollectionUtil.isEmpty(query.getList())){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        boolean b = this.userService.authOr(ClientContextHelper.getClientInfo().getId().toString(),query.getList());
        return Result.success(b);
    }

    @RequestSynchronization
    @ApiOperation(value = "分配指定角色的权限")
    @PostMapping(value = "/assignOrRemoveRole")
    public Result assignOrRemoveRole(@Validated @RequestBody AssignQuery query) {
        if(BeanUtil.isEmpty(query)){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        this.userService.assignOrRemoveRole(query.getId() ,query.getAssignIds());
        return Result.success();
    }

    @ApiOperation(value = "刷新token")
    @PostMapping(value = "/refresh/token")
    public Result refreshToken(){
        StpUtil.updateLastActiveToNow();
        return Result.success(StpUtil.getTokenValue());
    }

    @RequestSynchronization
    @ApiOperation(value = "查询当前用户的信息")
    @PostMapping(value = "/query/current")
    public Result<UserInfoVo> queryCurrent(){
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        User user = this.userService.getOneByUid(clientInfo.getId().toString());
        return Result.success(BeanUtil.copyProperties(user , UserInfoVo.class));
    }

    @RequestSynchronization
    @ApiOperation(value = "更新当前用户信息")
    @PostMapping(value = "/updateNickname")
    public Result update(@RequestParam String nickname){
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        this.userService.updateByUid(clientInfo.getId().toString() ,new UserQuery().setNickname(nickname));
        return Result.success();
    }

    /**
     * 调用该接口用户需前置获取更新校验
     * 本接口使用用户的动态secret进行md5加密校验，所以在使用该接口前使用动态secret生成校验码即可
     * @param query
     * @return
     */
    @CertificateValid(type = "captchaSms" ,contentVar = "query.phone")
    @RequestSynchronization
    @ApiOperation(value = "更新当前用户的手机")
    @PostMapping(value = "/updatePhone")
    public Result updatePhone(@Validated @RequestBody UserQuery query){
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        this.userService.updateByUid(clientInfo.getId().toString() ,new UserQuery().setPhone(query.getPhone()));
        return Result.success();
    }

    /**
     * 调用该接口用户需前置获取更新校验
     * 本接口使用用户的动态secret进行md5加密校验，所以在使用该接口前使用动态secret生成校验码即可
     * @param query
     * @return
     */
    @CertificateValid(type = "captchaMail" ,contentVar = "query.mail")
    @RequestSynchronization
    @ApiOperation(value = "更新当前用户的邮箱")
    @PostMapping(value = "/updateMail")
    public Result updateMail(@Validated @RequestBody UserQuery query){
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        this.userService.updateByUid(clientInfo.getId().toString() ,new UserQuery().setMail(query.getMail()));
        return Result.success();
    }

    /**
     * 调用该接口用户需前置获取更新校验
     * 本接口使用用户的动态secret进行md5加密校验，所以在使用该接口前使用动态secret生成校验码即可
     * @return
     */
    @CertificateValid
    @RequestSynchronization
    @ApiOperation(value = "注销用户")
    @PostMapping(value = "/cancel")
    public Result cancel(){
        ClientInfo clientInfo = ClientContextHelper.getClientInfo();
        this.userService.markDelete(clientInfo.getId().toString());
        return Result.success();
    }

    @ApiOperation(value = "登出")
    @PostMapping(value = "/logout")
    public Result logout(){
        StpUtil.logout();
        return Result.success();
    }
}
