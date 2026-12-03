package com.teachdemo.ecommerce.controller;

import com.teachdemo.ecommerce.dto.aftersale.AfterSaleRequestResponse;
import com.teachdemo.ecommerce.dto.common.ApiResponse;
import com.teachdemo.ecommerce.security.AgentServiceAuthenticationFilter;
import com.teachdemo.ecommerce.security.RequestIdentityResolver;
import com.teachdemo.ecommerce.service.AfterSaleRequestService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "After-sale", description = "Query after-sale facts for the Agent")
@RestController
@RequestMapping("/api/after-sale")
public class AfterSaleController {

    private final AfterSaleRequestService afterSaleRequestService;
    private final RequestIdentityResolver requestIdentityResolver;

    public AfterSaleController(AfterSaleRequestService afterSaleRequestService,
                               RequestIdentityResolver requestIdentityResolver) {
        this.afterSaleRequestService = afterSaleRequestService;
        this.requestIdentityResolver = requestIdentityResolver;
    }

    @GetMapping("/requests")
    @Operation(summary = "List after-sale requests by order number")
    public ApiResponse<List<AfterSaleRequestResponse>> listRequests(
        @RequestParam("orderNo") String orderNo,
        @RequestHeader(value = AgentServiceAuthenticationFilter.DELEGATED_USER_HEADER, required = false)
        String delegatedUserId,
        Authentication authentication) {
        String currentUserId = requestIdentityResolver.currentUserId(authentication, delegatedUserId);
        return ApiResponse.success(afterSaleRequestService.listByOrderNo(orderNo, currentUserId));
    }
}
