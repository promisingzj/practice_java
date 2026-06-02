package org.example;

import java.io.*;
import java.util.Base64;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class StudentRedisHandler {

    // 1. Student对象 → 序列化 → GZIP压缩 → Base64编码（存入Redis）
    public static String studentToRedisValue(Student student) throws IOException {
        // 序列化Student为byte[]
        byte[] studentBytes = serializeStudent(student);
        // GZIP压缩
        byte[] compressedBytes = gzipCompress(studentBytes);
        // Base64编码为String（存入Redis）
        return Base64.getEncoder().encodeToString(compressedBytes);
    }

    // 2. 从Redis读取Base64字符串 → 解码 → 解压 → 反序列化为Student
    public static Student redisValueToStudent(String redisValue) throws IOException, ClassNotFoundException {
        if (redisValue == null || redisValue.isEmpty()) {
            return null;
        }
        // Base64解码为GZIP压缩字节
        byte[] compressedBytes = Base64.getDecoder().decode(redisValue);
        // GZIP解压为原始序列化字节
        byte[] studentBytes = gzipUncompress(compressedBytes);
        // 反序列化为Student对象
        return deserializeStudent(studentBytes);
    }

    // 序列化Student为byte[]（Java原生序列化）
    private static byte[] serializeStudent(Student student) throws IOException {
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        try (ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(student);
        }
        return bos.toByteArray();
    }

    // 反序列化byte[]为Student
    private static Student deserializeStudent(byte[] data) throws IOException, ClassNotFoundException {
        ByteArrayInputStream bis = new ByteArrayInputStream(data);
        try (ObjectInputStream ois = new ObjectInputStream(bis)) {
            return (Student) ois.readObject();
        }
    }

    // GZIP压缩（不变）
    private static byte[] gzipCompress(byte[] data) throws IOException {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        try (GZIPOutputStream gzip = new GZIPOutputStream(out)) {
            gzip.write(data);
        }
        return out.toByteArray();
    }

    // GZIP解压（不变）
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


    // 测试
    public static void main(String[] args) throws Exception {
        // 原始Student对象
//        Student originalStudent = new Student("张三", 20, "S2023001");
//        System.out.println("原始对象：" + originalStudent);
//
//        // 存入Redis的过程（转换为Base64字符串）
//        String redisValue = studentToRedisValue(originalStudent);
//        System.out.println("存入Redis的值（Base64）：" + redisValue);
//
//        // 从Redis读取并转换为Student
//        Student restoredStudent = redisValueToStudent(redisValue);
//        System.out.println("还原后的对象：" + restoredStudent);
    }
}