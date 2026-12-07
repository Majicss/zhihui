# 开发环境要求
node 版本10.21.0 最高为v16

npm  版本6.14.4

## 安装开发依赖
```
执行 npm install --legacy-peer-deps
```
### 运行项目
```
npm run serve 
```
### 打包测试版本
```
npm run build 
```
### 打包上线版本
已自动处理压缩包,无需手动压缩。压缩包名为:dist.zip
```
npm run build:pre
```
### 请求地址配置
```
.env.preview  ==> VUE_APP_API_BASE_URL 线上版本接口地址
.env.development  ==> VUE_APP_API_BASE_URL 开发版本接口地址
在开发时,修改此内容需要重新运行项目
```
### 请求地址配置
```
路由配置相关:
  1.文件路径:src/router/index.js
  2.官网首页路由前缀:/home  
  3.移动端路由前缀: /mobile  --公众号网页内容
  4.后端路由前缀: /admin
  (后端路由请不要设置'/home'或者是'/mobile'的路由,因为在路由守卫里面设置了indexOF判断,来处理不需要权限的路由)
  5.移动端开发目录 /views/phoneView    --业务相关
                  /views/home/phoneView  --首页相关
```
### 备注
```
特殊依赖(不用执行)  git+ssh://https://gitee.com/vacny/xlsx-styles.git --legacy-peer-deps
```