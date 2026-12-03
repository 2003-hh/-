package com.teachdemo.ecommerce.security;

import com.teachdemo.ecommerce.service.BusinessException;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;

@Component
public class RequestIdentityResolver {

    public String currentUserId(Authentication authentication, String delegatedUserId) {
        if (authentication == null || !authentication.isAuthenticated()) {
            throw BusinessException.forbidden("ORDER_ACCESS_DENIED", "当前调用没有可信用户身份");
        }
        boolean agentService = authentication.getAuthorities().stream()
            .anyMatch(authority -> AgentServiceAuthenticationFilter.SERVICE_ROLE.equals(authority.getAuthority()));
        if (agentService && StringUtils.hasText(delegatedUserId)) {
            return delegatedUserId.trim();
        }
        throw BusinessException.forbidden("ORDER_ACCESS_DENIED", "Agent 服务调用缺少可信的当前用户身份");
    }
}
