package com.mate.platform;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@MapperScan("com.mate.platform.mapper")
public class MateApplication {

    public static void main(String[] args) {
        SpringApplication.run(MateApplication.class, args);
        System.out.println("====== EduLink AI (MATE) 后端服务启动成功 ======");
    }

}