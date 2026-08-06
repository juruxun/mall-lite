package com.blake.malllite.controller;

import com.blake.malllite.common.Result;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
public class ErrorController {
    @GetMapping("/error")
    public Result<String> error(){
        String str=null;
        str.length();
        return Result.success("ok");
    }
}
