package com.teachdemo.ecommerce.controller;

import com.teachdemo.ecommerce.dto.common.ApiResponse;
import com.teachdemo.ecommerce.dto.test.TestPutRequest;
import com.teachdemo.ecommerce.dto.test.TestResponse;
import com.teachdemo.ecommerce.entity.Test;
import com.teachdemo.ecommerce.service.TestService;
import org.apache.ibatis.annotations.Delete;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/practice/test")
public class TestController {
    private final TestService testService;

    public TestController(TestService testService) {
        this.testService = testService;
    }

    @GetMapping("/{id}")
    public ApiResponse<TestResponse> getById(@PathVariable("id") Long id) {
        return ApiResponse.success(testService.findById(id));
    }

    @PostMapping(consumes = "text/plain")
    public ApiResponse<Long> create(@RequestBody String title) {
        return ApiResponse.success(testService.insert(title));
    }

    @PutMapping("/{id}")
    public ApiResponse<TestResponse> update(@PathVariable("id") Long id, @RequestBody TestPutRequest testPutRequest) {
        Test test = new Test();
        test.setId(id);
        test.setTitle(testPutRequest.title());
        test.setCompleted(testPutRequest.completed());
        return ApiResponse.success(testService.update(test));
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> delete(@PathVariable("id") Long id) {
        testService.delete(id);

        return ApiResponse.success(null);
    }
}
