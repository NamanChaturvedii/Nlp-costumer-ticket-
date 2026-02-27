package com.customerplatform.ai_support_platform.common;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {

    @GetMapping("/health")
    public  String health(){
        return "Ai support system runs";
    }

}


