const CompressionWebpackPlugin = require("compression-webpack-plugin");
const FileManagerPlugin = require("filemanager-webpack-plugin");

module.exports = {
    lintOnSave: false,
    productionSourceMap: false,
    devServer: {
        host: "0.0.0.0",
        port: 9999, // 修改为你需要的端口号
        proxy: {
            "/api": {
                target: process.env.ZHIHUI_PROXY_TARGET_1 || "http://127.0.0.1:8080",
                changeOrigin: true,
                pathRewrite: {
                    "^/api": "/api",
                },
            },
            // DeepSeek R1 代理（开发环境使用）
            "/deepseek-api": {
                target: process.env.ZHIHUI_PROXY_TARGET_2 || "http://127.0.0.1:8080",
                changeOrigin: true,
                pathRewrite: {
                    "^/deepseek-api": "",
                },
            },
        },
    },
    chainWebpack: (config) => {
        config.plugins.delete("prefetch");
        config.module
            .rule("js")
            .test(/\.m?jsx?$/)
            .use("thread-loader")
            .before("cache-loader")
            .loader("thread-loader")
            .options({
                workers: 4,
                // 默认为 20
                workerParallelJobs: 50,
            })
            .end();
        config.module
            .rule("vue")
            .test(/\.vue$/)
            .use("thread-loader")
            .before("cache-loader")
            .loader("thread-loader")
            .options({
                workers: 4,
                // 默认为 20
                workerParallelJobs: 50,
            })
            .end();
        if (process.env.NODE_ENV === "production") {
            // 生产环境进行gzip压缩
            config.plugin("compression-webpack-plugin").use(
                new CompressionWebpackPlugin({
                    test: /\.(js|css|html)$/,
                    threshold: 10240,
                })
            );
        }
    },
    configureWebpack:
        process.env.npm_lifecycle_event == "build:pre"
            ? {
                  //webpack的相关配置在这里
                  plugins: [
                      new FileManagerPlugin({
                          events: {
                              //初始化 filemanager-webpack-plugin 插件实例
                              onEnd: {
                                  delete: [
                                      //首先需要删除项目根目录下的dist.zip
                                      "./web.zip",
                                  ],
                                  archive: [
                                      //然后我们选择dist文件夹将之打包成dist.zip并放在根目录
                                      {
                                          source: "./dist",
                                          destination: "./web.zip",
                                      },
                                  ],
                              },
                          },
                      }),
                  ],
              }
            : {},
    css: {
        loaderOptions: {
            less: {
                lessOptions: {
                    javascriptEnabled: true,
                },
            },
        },
    },
};
