package com.egao.common.component.minio.service;

import cn.hutool.core.date.DateUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.egao.common.component.minio.config.MinioBucket;
import com.egao.common.component.minio.config.MinioConfig;
import com.egao.common.core.exception.ParameterException;
import com.egao.common.core.web.JsonResult;
import io.minio.GetPresignedObjectUrlArgs;
import io.minio.MinioClient;
import io.minio.PutObjectArgs;
import io.minio.http.Method;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

/**
 * Minio 上传服务
 *
 * @author lym
 */
@Service
public class MinioService {

    @Autowired
    private MinioConfig minioConfig;

    /**
     * 合法文件后缀名 字符串逗号分隔
     */
    @Value("${minio.suffixs}")
    private String suffixs;

    @Value("${minio.endpoint:#{null}}")
    private String endpoint;

    @Value("${service:#{null}}")
    private String service;

    @Value("${spring.profiles.active:dev}")
    private String active;

    private final Logger logger = LoggerFactory.getLogger(MinioService.class.getName());

    /**
     * 上传文件到Minio存储桶
     * 上传到参数存储桶当前日期文件夹下
     *
     * @param file   文件
     * @param bucket 存储桶名称
     * @return url访问路径 name文件名称
     */
    public JsonResult uploadBucket(MultipartFile file, String bucket) {
        if (file == null) {
            throw new ParameterException("上传失败：上传文件错误");
        }

        if (StrUtil.isBlank(bucket)) {
            throw new ParameterException("上传失败：上传存储错误");
        }

        try {
            MinioClient minioClient = minioConfig.minioClient();

            // 文件名称
            String fileName = file.getOriginalFilename();

            // 文件类型
            String suffixName = fileName.substring(fileName.lastIndexOf("."));

            // 验证文件格式
            if (!verifySuffix(suffixName)) {
                return JsonResult.error("上传失败：上传文件不合法");
            }

            // 新文件名
            String objectName = IdUtil.simpleUUID() + suffixName;

            // 文件类型
            String fileType = file.getContentType();

            // 日期路径(当前日期)
            String datePath = DateUtil.format(new Date(), "yyyy/MM/dd");

            // 路径 + 文件对象
            String path = datePath + "/" + objectName;

            // 上传
            minioClient.putObject(
                PutObjectArgs.builder()
                    .bucket(bucket)
                    .object(path)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .contentType(fileType)
                    .build()
            );

            // 私有桶：入库用路径式地址；浏览器展示必须用预签名 URL
            String objectBaseUrl = buildObjectBaseUrl(bucket, path);
            String preview = getPresignedObjectUrl(bucket, path, 7 * 24 * 3600);

            return JsonResult.ok("上传成功").put("url", objectBaseUrl)
                    .put("preview", preview)
                    .put("path", path)
                    .put("name", fileName);
        } catch (Exception e) {
            logger.error("MINIO ERROR: bucket={}, error={}", bucket, e.getMessage(), e);
            return JsonResult.error("上传异常: " + e.getMessage());
        }
    }

    /**
     * 上传文件到Minio默认存储桶
     * 上传到默认存储桶+路径参数+当前日期文件夹下
     *
     * @param file 文件
     * @param path 存储路径 以/开头 例：/files/pdf
     * @return url访问路径 name文件名称
     */
    public JsonResult uploadPath(MultipartFile file, String path) {
        if (file == null) {
            throw new ParameterException("上传失败：上传文件错误");
        }

        if (StrUtil.isBlank(path)) {
            throw new ParameterException("上传失败：上传路径错误");
        }

        try {
            MinioClient minioClient = minioConfig.minioClient();

            // 文件名称
            String fileName = file.getOriginalFilename();

            // 文件类型
            String suffixName = fileName.substring(fileName.lastIndexOf("."));

            // 验证文件格式
            if (!verifySuffix(suffixName)) {
                return JsonResult.error("上传失败：上传文件不合法");
            }

            // 新文件名
            String objectName = IdUtil.simpleUUID() + suffixName;

            // 文件类型
            String fileType = file.getContentType();

            // 日期路径(当前日期)
            String datePath = DateUtil.format(new Date(), "yyyy/MM/dd");

            // 路径 + 文件对象
            path = path + "/" + datePath + "/" + objectName;

            // 上传
            minioClient.putObject(
                PutObjectArgs.builder()
                    .bucket(MinioBucket.MINIO_BUCKET)
                    .object(path)
                    .stream(file.getInputStream(), file.getSize(), -1)
                    .contentType(fileType)
                    .build()
            );

            String objectBaseUrl = buildObjectBaseUrl(MinioBucket.MINIO_BUCKET, path);
            String preview = getPresignedObjectUrl(MinioBucket.MINIO_BUCKET, path, 7 * 24 * 3600);

            return JsonResult.ok("上传成功").put("url", objectBaseUrl)
                    .put("preview", preview)
                    .put("name", fileName)
                    .put("path", path);
        } catch (Exception e) {
            logger.error("MINIO ERROR: path={}, error={}", path, e.getMessage(), e);
            return JsonResult.error("上传异常: " + e.getMessage());
        }
    }

    /**
     * 获取临时文件路径
     * @param bucket 存储桶
     * @param objectPath 地址
     * @return
     */
    public String getPreSignedObjectUrl(String bucket, String objectPath) {
        return getPresignedObjectUrl(bucket, objectPath, 600);
    }

    /**
     * 生成预签名访问地址
     */
    public String getPresignedObjectUrl(String bucket, String objectPath, int expirySeconds) {
        if (StrUtil.isBlank(objectPath)) {
            return "";
        }
        try {
            MinioClient minioClient = minioConfig.minioClient();
            return minioClient.getPresignedObjectUrl(
                GetPresignedObjectUrlArgs.builder()
                    .method(Method.GET)
                    .bucket(bucket)
                    .object(objectPath)
                    .expiry(expirySeconds)
                    .build()
            );
        } catch (Exception e) {
            logger.error("获取预签名URL失败", e);
            return "";
        }
    }

    /**
     * 路径式对象地址（不含签名），适合入库；展示时配合 {@link #refreshPresignedUrlForStoredObject(String)}
     */
    public String buildObjectBaseUrl(String bucket, String objectPath) {
        String base = StrUtil.removeSuffix(resolveCurrentEndpoint(), "/");
        return base + "/" + bucket + "/" + objectPath;
    }

    /**
     * 将已保存的 MinIO 对象地址（路径式或过期预签名）转为新的预签名 URL，供页面展示。
     *
     * 获取当前运行环境的 endpoint，生产用 service，开发用 endpoint
     */
    private String resolveCurrentEndpoint() {
        if (StrUtil.isNotBlank(service) && !"dev".equals(active)) {
            return service;
        }
        if (StrUtil.isNotBlank(endpoint)) {
            return endpoint;
        }
        return "http://127.0.0.1:9005";
    }

    public String refreshPresignedUrlForStoredObject(String storedUrl) {
        if (StrUtil.isBlank(storedUrl)) {
            return storedUrl;
        }
        String withoutQuery = StrUtil.subBefore(storedUrl, "?", false);
        String base = StrUtil.removeSuffix(resolveCurrentEndpoint(), "/");
        if (!withoutQuery.startsWith(base)) {
            return storedUrl;
        }
        String remainder = withoutQuery.substring(base.length());
        if (remainder.startsWith("/")) {
            remainder = remainder.substring(1);
        }
        int slash = remainder.indexOf('/');
        if (slash <= 0 || slash >= remainder.length() - 1) {
            return storedUrl;
        }
        String bucket = remainder.substring(0, slash);
        String objectKey = remainder.substring(slash + 1);
        if (StrUtil.isBlank(objectKey)) {
            return storedUrl;
        }
        String fresh = getPresignedObjectUrl(bucket, objectKey, 7 * 24 * 3600);
        return StrUtil.isNotBlank(fresh) ? fresh : storedUrl;
    }

    /**
     * 验证上传文件后缀名是否符合格式要求
     *
     * @param suffix 上传文件后缀名
     * @return true合法 false不合法
     */
    private boolean verifySuffix(String suffix) {
        String[] suffixArr = suffixs.split(",");
        for (String s : suffixArr) {
            if (suffix.toLowerCase().equals(s)) {
                return true;
            }
        }
        return false;
    }

}
