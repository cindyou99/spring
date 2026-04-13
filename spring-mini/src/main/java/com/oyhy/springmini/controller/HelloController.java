package com.oyhy.springmini.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

/**
 * @author ouyanghongyan
 * @description
 * @date 2026/4/12
 **/
@RestController
public class HelloController {
    // 1. 首页
    @GetMapping("/")
    public String index(){
        return "Spring Boot 极简项目已启动";
    }

    // 2. 带参数GET
    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "world") String name) {
        return "Hello " + name;
    }

    // 3. 路径参数
    @GetMapping("/user/{id}")
    public String user(@PathVariable Long id){
        return "用户ID：" + id;
    }

    // 4. 返回JSON
    @GetMapping("/json")
    public Map<String, Object> json(){
        Map<String, Object> map = new HashMap<>();
        map.put("code", 200);
        map.put("msg", "success");
        map.put("data", "极简JSON接口");
        return map;
    }
}
