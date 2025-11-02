package com.pblgllgs.propertyconfigurations.controller;

import com.pblgllgs.propertyconfigurations.serivice.TestService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class TestController {

    private final TestService testService;

    @GetMapping
    public String getSecret(){
        return testService.fetchSecret();
    }

}
