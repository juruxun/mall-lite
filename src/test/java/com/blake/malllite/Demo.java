package com.blake.malllite;

import com.aliyun.oss.OSS;
import com.aliyun.oss.OSSClientBuilder;
import com.aliyun.oss.model.PutObjectRequest;

import java.io.File;

public class Demo {
    public static void main(String[] args) {
        // 1. 基础配置
        String endpoint = "https://oss-cn-beijing.aliyuncs.com"; // 你的 Endpoint
        String accessKeyId = "YOUR_ACCESS_KEY_ID" ;//"LTAI5t8vUH59csk9vnVCEmAr";               // 你的 AccessKey ID
        String accessKeySecret = "YOUR_ACCESS_KEY_SECRET";       // 你的 AccessKey Secret "bRRdl4Y28rNaj2FI9yrJ1lydW4OoWh"

        String bucketName = "java-lis-ai";
        String objectName = "001.png";                          // 上传到 OSS 后的文件名
        String filePath = "C:\\Users\\lishun\\Pictures\\Screenshots\\屏幕截图 2026-07-29 090451.png";  // 本地文件路径

        // 2. 创建 OSSClient 实例
        OSS ossClient = new OSSClientBuilder().build(endpoint, accessKeyId, accessKeySecret);

        try {
            // 3. 上传文件
            PutObjectRequest putObjectRequest = new PutObjectRequest(bucketName, objectName, new File(filePath));
            ossClient.putObject(putObjectRequest);
            System.out.println("上传成功！");
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            // 4. 关闭客户端
            if (ossClient != null) {
                ossClient.shutdown();
            }
        }
    }
}