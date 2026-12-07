package com.egao.common.core.config;

//import org.springframework.beans.factory.annotation.Value;
//import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
//import org.springframework.context.annotation.Bean;
//import org.springframework.context.annotation.Configuration;
//import org.springframework.context.annotation.Profile;
//import springfox.documentation.builders.ApiInfoBuilder;
//import springfox.documentation.builders.PathSelectors;
//import springfox.documentation.builders.RequestHandlerSelectors;
//import springfox.documentation.service.*;
//import springfox.documentation.spi.DocumentationType;
//import springfox.documentation.spi.service.contexts.SecurityContext;
//import springfox.documentation.spring.web.plugins.Docket;
//import springfox.documentation.swagger2.annotations.EnableSwagger2;
//
//import java.util.Collections;
//import java.util.List;

/**
 * Swagger生成api文档
 *
 * @author system
 */
//@EnableSwagger2
//@Configuration
//@Profile({"dev", "test"})
//@ConditionalOnProperty(name="swagger.enable",havingValue = "true")
//public class Swagger2Config {
//
//    @Value("${swagger.host:}")
//    private String host;
//
//    @Value("${api}")
//    private String api;
//
//    @Value("{swagger2.enable:false}")
//    private boolean enableSwagger;
//
//    private String packagePath = "com.egao";
//
//    @Bean
//    public Docket createLoginRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/login/**"))
//                .build()
//                .groupName("登录登出")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createSysRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/sys/**"))
//                .build()
//                .groupName("系统管理")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createMinioRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/minio/**"))
//                .build()
//                .groupName("Minio上传管理")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createPubliclyRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/publicly/**"))
//                .build()
//                .groupName("公共接口")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createCollegeRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/college/**"))
//                .build()
//                .groupName("学院功能")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createSchoolRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/school/**"))
//                .build()
//                .groupName("学校功能")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createStudentRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/student/**"))
//                .build()
//                .groupName("学生功能")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createGuidanceRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/guidance/**"))
//                .build()
//                .groupName("就业指导功能")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createCmsRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/cms/**"))
//                .build()
//                .groupName("内容管理")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//    @Bean
//    public Docket createCompanyRestApi() {
//        Docket docket = new Docket(DocumentationType.SWAGGER_2);
//        if ((host != null && !host.trim().isEmpty())) {
//            docket.host(host);
//        }
//        return docket
//                .apiInfo(apiInfo())
//                .enable(enableSwagger)
//                .select()
//                .apis(RequestHandlerSelectors.basePackage(packagePath))
//                .paths(PathSelectors.ant(api + "/company/**"))
//                .build()
//                .groupName("单位功能")
//                .securitySchemes(securitySchemes())
//                .securityContexts(securityContexts());
//    }
//
//
//    private ApiInfo apiInfo() {
//        return new ApiInfoBuilder()
//                .title("API文档")
//                .description("")
//                .version("0.1")
//                .termsOfServiceUrl("")
//                .build();
//    }
//
//    private List<SecurityScheme> securitySchemes() {
//        return Collections.singletonList(new ApiKey("Authorization", "Authorization", "header"));
//    }
//
//    private List<SecurityContext> securityContexts() {
//        AuthorizationScope[] scopes = {new AuthorizationScope("global", "accessEverything")};
//        List<SecurityReference> references = Collections.singletonList(new SecurityReference("Authorization", scopes));
//        return Collections.singletonList(SecurityContext.builder()
//                .securityReferences(references)
//                .forPaths(PathSelectors.any())
//                .build());
//    }
//
//}
