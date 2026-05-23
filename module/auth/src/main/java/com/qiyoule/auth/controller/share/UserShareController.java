package com.qiyoule.auth.controller.share;

import com.qiyoule.auth.domain.entity.User;
import com.qiyoule.auth.domain.query.*;
import com.qiyoule.auth.service.UserService;
import com.qiyoule.common.core.util.PatternUtil;
import com.qiyoule.common.security.aop.CertificateValid;
import com.qiyoule.common.web.apicode.ApiCodeHelper;
import com.qiyoule.common.web.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

/**
* com.qiyoule.auth.entity.User模型开放接口
*
* @author: auth
* @date: 2022-10-30
*/
@Api(tags="用户开放接口")
@RestController
@RequestMapping("/share/user")
public class UserShareController {

    @Autowired
    private UserService baseService;


    @ApiOperation(value = "手机注册")
    @CertificateValid(type = "captchaSms" ,contentVar = "phone")
    @PostMapping(value = "/register/sms")
    public Result registerPhone(@RequestParam String phone) {
        if(!PatternUtil.isPhone(phone)){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        this.baseService.registerByPhone(phone);
        return Result.success();
    }

    @ApiOperation(value = "邮箱注册")
    @CertificateValid(type="captchaMail" ,contentVar = "mail")
    @PostMapping(value = "/register/mail")
    public Result registerMail(@RequestParam String mail) {
        if(!PatternUtil.isMail(mail)){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        this.baseService.registerByMail(mail);
        return Result.success();
    }


    @ApiOperation(value = "账户注册")
    @CertificateValid(type="captcha")
    @PostMapping(value = "/register/username")
    public Result registerUsername(@Validated @RequestBody UsernameInfoQuery query) {
        this.baseService.registerByUsername(query.getUsername() ,query.getPassword());
        return Result.success();
    }

    @ApiOperation(value = "账户登录")
    @CertificateValid(type="captcha")
    @PostMapping(value = "/login/username")
    public Result loginUsername(@Validated @RequestBody UsernameInfoQuery query){
        User user = this.baseService.loginByUsername(query.getUsername() ,query.getPassword());
        return Result.success(this.baseService.loginAndGetToken(user));
    }

    @ApiOperation(value = "邮件登录")
    @CertificateValid(type="captchaMail",contentVar = "mail")
    @PostMapping(value = "/login/mail")
    public Result loginMail(@RequestParam String mail){
        if(!PatternUtil.isMail(mail)){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        User user = this.baseService.loginByMail(mail);
        return Result.success(this.baseService.loginAndGetToken(user));
    }

    /**
     * CertificateValid 注解用于校验用户是否通过短信验证码校验
     * @param phone
     * @return
     */
    @ApiOperation(value = "手机登录")
    @CertificateValid(type="captchaSms" ,contentVar = "phone")
    @PostMapping(value = "/login/phone")
    public Result loginPhone(@RequestParam String phone){
        if(!PatternUtil.isPhone(phone)){
            return Result.fail(ApiCodeHelper.USER.A0400());
        }
        User user = this.baseService.loginByPhone(phone);
        return Result.success(this.baseService.loginAndGetToken(user));
    }
}
