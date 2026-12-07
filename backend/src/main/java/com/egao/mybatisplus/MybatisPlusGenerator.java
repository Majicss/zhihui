package com.egao.mybatisplus;
import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.core.toolkit.StringPool;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.InjectionConfig;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.builder.ConfigBuilder;
import com.baomidou.mybatisplus.generator.config.po.TableInfo;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.FileType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class MybatisPlusGenerator {

    private static String projectRootPath = System.getProperty("user.dir") + "/src/main/java";

    private static String moduleRootParent = "com.egao.common.module.position";

    private static String moduleRootPath = "/"+moduleRootParent.replace(".","/")+"/";

    //这里生成了uep-service数据库中uep-test表的一系列增删改查操作，包括controller、service、serviceImpl、mapper、entity、mapper.xml
    public static void main(String[] args) {
        // 全局配置
        AutoGenerator autoGenerator = new AutoGenerator();
        autoGenerator.setGlobalConfig(new GlobalConfig().setOutputDir(projectRootPath)  //设置输出目录
                .setAuthor("ld")        //作者
                .setOpen(false)             //生成后是否自动打开目录
                .setFileOverride(true)      //设置文件存在时是否覆盖
                .setDateType(DateType.ONLY_DATE)    //生成的日期
                .setSwagger2(true));        //是否生成swagger注解

        // 数据源配置
        autoGenerator.setDataSource(new DataSourceConfig().setUrl("jdbc:mysql://127.0.0.1:3306/uep-service?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=GMT%2B8")
                .setDbType(DbType.MYSQL)
                .setDriverName("com.mysql.cj.jdbc.Driver")
                .setUsername("root")
                .setPassword("123456"));

        // 包配置
        PackageConfig pc = new PackageConfig().setParent(moduleRootParent);         //设置父包名
        pc.setController("controller")                  //设置controller所在的子包名
                .setService("service")                     //设置Service所在的子包名
                .setServiceImpl("impl")                 //设置ServiceImpl所在的子包名
                .setMapper("mapper")                      //设置Mapper所在的子包名
                .setEntity("entity")                      //设置Entity（实体类）所在的子包名
                .setXml("xml");                       //设置Mapper Xml所在的子包名
        autoGenerator.setPackageInfo(pc);
        //注入配置
        InjectionConfig cfg = new InjectionConfig() {
            @Override
            public void initMap() {
                // to do nothing
            }
        };

        String templatePath = "/templates/mapper.xml.vm";

        // 自定义输出配置
        List<FileOutConfig> focList = new ArrayList<>();
        // 自定义配置会被优先输出
        focList.add(new FileOutConfig(templatePath) {
            @Override
            public String outputFile(TableInfo tableInfo) {
                // 自定义输出文件名 ， 如果你 Entity 设置了前后缀、此处注意 xml 的名称会跟着发生变化！！
                String projectPath = System.getProperty("user.dir");
                return projectPath + "/src/main/resources/mapper/" + pc.getModuleName()
                        + "/" + tableInfo.getEntityName() + "Mapper" + StringPool.DOT_XML;
            }
        });

        cfg.setFileOutConfigList(focList);
        autoGenerator.setCfg(cfg);



        InjectionConfig injectionConfig = new InjectionConfig() {
            @Override
            public void initMap() {
                // 这里可以放置一些自定义的变量
            }
        }.setFileCreate(new IFileCreate() {


            @Override
            public boolean isCreate(ConfigBuilder configBuilder, FileType fileType, String filePath) {
                // 判断是否需要创建文件
                return true;
            }
        }).setFileOutConfigList(Collections.singletonList(new FileOutConfig(
                "/templates/entity.java.vm") {
            @Override
            public String outputFile(TableInfo tableInfo) {
                // 指定生成的文件路径
                return projectRootPath+moduleRootPath+"entity/"+tableInfo.getEntityName() + ".java";
            }
        }));
        autoGenerator.setCfg(injectionConfig);

        // 策略配置
        StrategyConfig strategy = new StrategyConfig();
        strategy.setNaming(NamingStrategy.underline_to_camel)                       // 设置表名转类名策略：下划线转驼峰
                .setLogicDeleteFieldName("deleted")
                .setColumnNaming(NamingStrategy.underline_to_camel)                 // 设置列名转属性名策略
                .setEntityLombokModel(true)                                         // 设置实体类使用Lombok模型
                .setRestControllerStyle(true)                                       // 设置Controller使用REST风格
                .setInclude("urgent_majors_item")                                             // 指定需要生成代码的表名
                .setControllerMappingHyphenStyle(true)
//                .setSuperEntityClass("com.example.core.web.BaseEntity")          //设置entity继承的父类
//                .setSuperControllerClass("com.example.core.web.BaseController")       设置controller继承的父类
//                .setSuperEntityColumns("id")                                        //写于父类的公共字段
                .setEntityTableFieldAnnotationEnable(true);
//        System.out.println("Builder 模式是否启用: " + strategy.isEntityBuilderModel());
        autoGenerator.setStrategy(strategy);

        autoGenerator.setTemplate(new TemplateConfig()
                .setController("/templates/controller.java.vm"));

//        autoGenerator.setTemplateEngine(new FreemarkerTemplateEngine());

        autoGenerator.execute();
    }
}
