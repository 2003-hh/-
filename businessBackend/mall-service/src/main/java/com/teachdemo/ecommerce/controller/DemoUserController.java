package com.teachdemo.ecommerce.controller;

import com.teachdemo.ecommerce.dto.common.ApiResponse;
import com.teachdemo.ecommerce.dto.demouser.DemoUserCreateRequest;
import com.teachdemo.ecommerce.dto.demouser.DemoUserResponse;
import com.teachdemo.ecommerce.service.DemoUserService;
import org.springframework.context.annotation.Profile;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Profile("course-debug")
@RestController
@RequestMapping("/api/users")
public class DemoUserController {

    private final DemoUserService demoUserService;

    public DemoUserController(DemoUserService demoUserService) {
        this.demoUserService = demoUserService;
    }

    @PostMapping("/demo")
    public ApiResponse<DemoUserResponse> createDemoUser(@RequestBody DemoUserCreateRequest request) {
        return ApiResponse.success(demoUserService.createDemoUser(request));
    }
}
