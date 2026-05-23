package com.qiyoule.base.module.captcha.controller.share;


import com.qiyoule.common.security.domain.Certificate;
import com.qiyoule.common.security.helper.ClientContextHelper;
import com.qiyoule.common.security.helper.CertificateHelper;
import com.qiyoule.common.web.result.Result;
import io.swagger.annotations.Api;
import io.swagger.annotations.ApiOperation;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * 证书开放接口
 * @author huwei
 * @date 2023/9/17 13:28
 */
@Api(tags = "证书开放接口")
@RestController
@RequestMapping("/share/certificate")
public class CertificateShareController {

    /**
     * 校验证书
     */
    @ApiOperation("校验证书")
    @PostMapping("/valid")
    public Result valid(){
        return Result.success(CertificateHelper.valid(ClientContextHelper.getCertificate()));
    }

    /**
     * 校验证书并获取证书内容
     */
    @ApiOperation("校验证书并获取内容")
    @PostMapping("/validAndGetContent")
    public Result validAndGetContent(){
        String certificate = ClientContextHelper.getCertificate();
        Certificate c = CertificateHelper.parse(certificate);
        Object r =  CertificateHelper.valid(c) ? c.getContent() : null;
        return Result.success(r);
    }
}
