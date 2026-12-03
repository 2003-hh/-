package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.Test;
import org.apache.ibatis.annotations.Param;

import java.util.Optional;

public interface TestRepository {

    Optional<Test> findById(@Param("id") Long id);

    Long insert (@Param("row") Test row);

    int update(@Param("row") Test row);

    int delete(@Param("id") Long id);
}