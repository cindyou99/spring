package com.oyhy.springdemo.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author ouyanghongyan
 * @description
 * @date 2026/4/12
 **/
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello(){

//        return "极简 Spring Boot 项目运行成功！";
        return "欧阳红艳 何泽轩";
    }
}
