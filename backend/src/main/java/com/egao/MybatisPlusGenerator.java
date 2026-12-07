package com.egao;
import com.baomidou.mybatisplus.annotation.DbType;
import com.baomidou.mybatisplus.generator.AutoGenerator;
import com.baomidou.mybatisplus.generator.config.*;
import com.baomidou.mybatisplus.generator.config.rules.DateType;
import com.baomidou.mybatisplus.generator.config.rules.NamingStrategy;

public class MybatisPlusGenerator {

    private static String projectRootPath = System.getProperty("user.dir") + "/src/main/java";

    private static String moduleRootParent = "com.egao.common.module.employRecord";

    private static String moduleRootPath = "/"+moduleRootParent.replace(".","/")+"/";

    //这里生成了uep-service数据库中uep-test表的一系列增删改查操作，包括controller、service、serviceImpl、mapper、entity、mapper.xml
    public static void main(String[] args) {
        AutoGenerator autoGenerator = new AutoGenerator();
        autoGenerator.setGlobalConfig(new GlobalConfig().setOutputDir(projectRootPath)
                .setAuthor("Athrun")
                .setOpen(false)
                .setFileOverride(true)
                .setDateType(DateType.ONLY_DATE)
                .setSwagger2(true));
        autoGenerator.setDataSource(new DataSourceConfig().setUrl("jdbc:mysql://127.0.0.1:3306/uep-service?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=GMT%2B8")
                .setDbType(DbType.MYSQL)
                .setDriverName("com.mysql.cj.jdbc.Driver")
                .setUsername("root")
                .setPassword("qwerasdf"));


        PackageConfig pc = new PackageConfig().setParent(moduleRootParent);
        autoGenerator.setPackageInfo(pc);
//                .setController("module.system.transfer")
//                .setService("module.system.transfer")
//                .setServiceImpl("module.system.transfer")
//                .setMapper("module.system.transfer")
//                .setEntity("module.system.transfer")
//                .setXml("module.system.transfer"));

//        InjectionConfig cfg = new InjectionConfig() {
//            @Override
//            public void initMap() {
//                // to do nothing
//            }
//        };

//        String templatePath = "/templates/mapper.xml.vm";
//
//        // 自定义输出配置
//        List<FileOutConfig> focList = new ArrayList<>();
//        // 自定义配置会被优先输出
//        focList.add(new FileOutConfig(templatePath) {
//            @Override
//            public String outputFile(TableInfo tableInfo) {
//                // 自定义输出文件名 ， 如果你 Entity 设置了前后缀、此处注意 xml 的名称会跟着发生变化！！
//                String projectPath = System.getProperty("user.dir");
//                return projectPath + "/src/main/resources/mapper/" + pc.getModuleName()
//                        + "/" + tableInfo.getEntityName() + "Mapper" + StringPool.DOT_XML;
//            }
//        });
//
//        cfg.setFileOutConfigList(focList);
//        autoGenerator.setCfg(cfg);



//        InjectionConfig injectionConfig = new InjectionConfig() {
//            @Override
//            public void initMap() {
//                // 这里可以放置一些自定义的变量
//            }
//        }.setFileCreate(new IFileCreate() {
//            @Override
//            public boolean isCreate(ConfigBuilder configBuilder, FileType fileType, String filePath) {
//                // 判断是否需要创建文件
//                return true;
//            }
//        }).setFileOutConfigList(Collections.singletonList(new FileOutConfig(
//                "/templates/entity.java.vm") {
//            @Override
//            public String outputFile(TableInfo tableInfo) {
//                // 指定生成的文件路径
//                return projectRootPath+moduleRootPath+"entity/"+tableInfo.getEntityName() + ".java";
//            }
//        }));
//        autoGenerator.setCfg(injectionConfig);

        StrategyConfig strategy = new StrategyConfig();
        strategy.setNaming(NamingStrategy.underline_to_camel)
                .setLogicDeleteFieldName("deleted")
                .setColumnNaming(NamingStrategy.underline_to_camel)
                .setEntityLombokModel(true)
                .setRestControllerStyle(true)
                .setInclude("employment_record")
                .setControllerMappingHyphenStyle(true)
//                .setSuperControllerClass("com.egao.common.core.web.BaseController")
//                .setSuperEntityColumns("id")
                .setEntityTableFieldAnnotationEnable(true);
//        System.out.println("Builder 模式是否启用: " + strategy.isEntityBuilderModel());
        autoGenerator.setStrategy(strategy);

        autoGenerator.setTemplate(new TemplateConfig()
                .setController("/templates/controller.java.vm"));

//        autoGenerator.setTemplateEngine(new FreemarkerTemplateEngine());

        autoGenerator.execute();
    }
}
