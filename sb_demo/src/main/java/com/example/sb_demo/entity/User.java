package com.example.sb_demo.entity;
import lombok.Data;
import java.util.Date;
@Data
public class User {
    // Long类型，对应数据库的BIGINT
    private Long id;
    private  String name;
    private  Integer age;
    // 数据库使用 下划线命名（created_time）
    // java 采用驼峰命名法（createdTime）
    // 这一步允许名字不完全一样，JAVA 可自动转换
    private  Date createdTime;
    private  Date updatedTime;
}
