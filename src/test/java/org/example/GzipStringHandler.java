package org.example;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class GzipStringHandler {

    // 1. GZIP压缩 byte[] -> 压缩后的byte[] -> Base64编码为String（用于存入Redis）
    public static String compressToBase64String(byte[] data) throws IOException {
        // 先GZIP压缩
        byte[] compressed = gzipCompress(data);
        // 再Base64编码为String（避免二进制直接转String导致的损坏）
        return Base64.getEncoder().encodeToString(compressed);
    }

    // 2. 从Redis读取String（Base64编码的GZIP数据） -> 解码为byte[] -> GZIP解压
    public static byte[] decompressFromBase64String(String base64Str) throws IOException {
        if (base64Str == null || base64Str.isEmpty()) {
            return null;
        }
        // 先Base64解码为GZIP压缩后的byte[]
        byte[] compressed = Base64.getDecoder().decode(base64Str);
        // 再GZIP解压
        return gzipUncompress(compressed);
    }

    // GZIP压缩（原方法不变）
    private static byte[] gzipCompress(byte[] data) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (GZIPOutputStream gzip = new GZIPOutputStream(out)) {
            gzip.write(data);
        }
        return out.toByteArray();
    }

    // GZIP解压（原方法不变）
    private static byte[] gzipUncompress(byte[] data) throws IOException {
        ByteArrayInputStream in = new ByteArrayInputStream(data);
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (GZIPInputStream gzip = new GZIPInputStream(in)) {
            byte[] buffer = new byte[1024];
            int len;
            while ((len = gzip.read(buffer)) != -1) {
                out.write(buffer, 0, len);
            }
        }
        return out.toByteArray();
    }


    // 测试示例
    public static void main(String[] args) throws IOException {
        // 原始数据（比如Student对象转byte[]，这里用字符串模拟）
        String originalData = "这是一段需要压缩存储的大数据";
        byte[] originalBytes = originalData.getBytes("UTF-8");

        // 1. 压缩并转为Base64字符串存入Redis
        String redisValue = compressToBase64String(originalBytes);
        System.out.println("存入Redis的String：" + redisValue);

        // 2. 从Redis读取String并解压
   
    }
}