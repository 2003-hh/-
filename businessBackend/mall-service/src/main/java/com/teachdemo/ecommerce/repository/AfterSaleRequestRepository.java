package com.teachdemo.ecommerce.repository;

import com.teachdemo.ecommerce.entity.AfterSaleRequest;
import java.util.List;
import org.apache.ibatis.annotations.Param;

public interface AfterSaleRequestRepository {

    List<AfterSaleRequest> findByOrderNo(@Param("orderNo") String orderNo);
}
