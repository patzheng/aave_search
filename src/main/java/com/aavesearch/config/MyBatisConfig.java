package com.aavesearch.config;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.context.annotation.Configuration;

@Configuration
@MapperScan("com.aavesearch.mapper")
public class MyBatisConfig {
}