package com.deploy.deploy;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class DeployController {
    @GetMapping("/")
    public String getString() {
        return "let's test this out";
    }
    
}   
