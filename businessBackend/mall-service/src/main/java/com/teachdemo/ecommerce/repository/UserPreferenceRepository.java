package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.UserPreference;
import org.apache.ibatis.annotations.Param;

public interface UserPreferenceRepository {

    int insert(@Param("row") UserPreference row);
}
