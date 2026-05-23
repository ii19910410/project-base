package com.qiyoule.common.swagger;

import com.qiyoule.common.core.constants.SystemConstants;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import springfox.documentation.builders.PathSelectors;
import springfox.documentation.builders.RequestHandlerSelectors;
import springfox.documentation.service.*;
import springfox.documentation.spi.DocumentationType;
import springfox.documentation.spi.service.contexts.SecurityContext;
import springfox.documentation.spring.web.plugins.ApiSelectorBuilder;
import springfox.documentation.spring.web.plugins.Docket;
import springfox.documentation.swagger2.annotations.EnableSwagger2;

import java.util.*;

/**
* swagger 统一配置
* @author huwei
* @date 2022/7/5 16:49
*/
@Configuration
@EnableSwagger2
public class SwaggerConfig {
    /**
     * 默认的排除路径，排除Spring Boot默认的错误处理路径和端点
     */
    private static final List<String> DEFAULT_EXCLUDE_PATH = Arrays.asList("/handler", "/actuator/**");

    @Bean
    public Docket docket() {
        Set<String> set = new HashSet<>();
        set.add("https");
        set.add("http");
        ApiSelectorBuilder builder = new Docket(DocumentationType.SWAGGER_2).pathMapping("/")
                .enable(true)
                .apiInfo(apiInfo())
                .select()
                .apis(RequestHandlerSelectors.basePackage(SystemConstants.PROJECT_BASE_PACKAGE))
                .paths(PathSelectors.any());
        DEFAULT_EXCLUDE_PATH.forEach(p -> builder.paths(PathSelectors.ant(p).negate()));
        return builder.build().protocols(set).securitySchemes(securitySchemes()).securityContexts(securityContexts());
    }


    private ApiInfo apiInfo() {
        Contact contact = new Contact("测试", "qiyoule.cn", "jjs@qq.com");
        return new ApiInfo("测试API文档",
                "",
                "1.0.0",
                "qiyoule.cn",
                contact,
                "Apache 2.0",
                "http://www.apache.org/licenses/LICENSE-2.0",
                new ArrayList<>());
    }

    /**
     * 设置授权信息
     */
    private List<SecurityScheme> securitySchemes() {
        List<ApiKey> result = new ArrayList<>();
        ApiKey apiKey = new ApiKey("Authorization", "Authorization", "Header");
        result.add(apiKey);
        return Collections.singletonList(apiKey);
    }

    /**
     * 授权信息全局应用
     */
    private List<SecurityContext> securityContexts() {
        return Collections.singletonList(
                SecurityContext.builder()
                        .securityReferences(Collections.singletonList(new SecurityReference("Authorization", new AuthorizationScope[]{new AuthorizationScope("global", "Authorization")})))
                        .build()
        );
    }
}
