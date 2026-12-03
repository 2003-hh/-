package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.UserProfile;
import java.util.Optional;
import org.apache.ibatis.annotations.Param;

public interface    UserProfileRepository {

    Optional<UserProfile> findByUserId(@Param("userId") String userId);
    int insert(@Param("row") UserProfile row);
}
