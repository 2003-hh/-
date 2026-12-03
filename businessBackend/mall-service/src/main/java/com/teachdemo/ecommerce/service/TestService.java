package com.teachdemo.ecommerce.service;

import com.teachdemo.ecommerce.dto.test.TestResponse;
import com.teachdemo.ecommerce.entity.Test;
import com.teachdemo.ecommerce.repository.TestRepository;
import org.springframework.stereotype.Service;

@Service
public class TestService {
    private final TestRepository testRepository;

    public TestService(TestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public TestResponse findById(Long id) {
        Test row = testRepository.findById(id)
                .orElseThrow(() -> BusinessException.notFound(
                "TEST_NOT_FOUND", "这条测试记录不存在"));

        return new TestResponse(row.getId(), row.getTitle(), row.getCompleted());
    }

    public Long insert(String title) {
        Test row = new Test();
        row.setTitle(title);

        Long count = testRepository.insert(row); // 这里得到啥呢 ？

        return row.getId();
    }

    public TestResponse update(Test row) {
        testRepository.update(row);

        return findById(row.getId());
    }

    public void delete(Long id) {
        int count = testRepository.delete(id);

        if (count == 0) {
            BusinessException.notFound("TEST_NOT_FOUND", "这条测试记录不存在");
        }
    }
}
