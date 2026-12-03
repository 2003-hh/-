package com.teachdemo.ecommerce.service;

import com.teachdemo.ecommerce.dto.demouser.DemoUserCreateRequest;
import com.teachdemo.ecommerce.dto.demouser.DemoUserResponse;
import com.teachdemo.ecommerce.dto.demouser.UserPreferenceResponse;
import com.teachdemo.ecommerce.dto.demouser.UserProfileResponse;
import com.teachdemo.ecommerce.entity.UserPreference;
import com.teachdemo.ecommerce.entity.UserProfile;
import com.teachdemo.ecommerce.repository.UserPreferenceRepository;
import com.teachdemo.ecommerce.repository.UserProfileRepository;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/** 为课程调试台创建演示用户，同时保存用户资料和商城偏好。 */
@Profile("course-debug")
@Service
public class DemoUserService {

    private final UserProfileRepository userProfileRepository;
    private final UserPreferenceRepository userPreferenceRepository;

    public DemoUserService(UserProfileRepository userProfileRepository,
                           UserPreferenceRepository userPreferenceRepository) {
        this.userProfileRepository = userProfileRepository;
        this.userPreferenceRepository = userPreferenceRepository;
    }

    @Transactional
    public DemoUserResponse createDemoUser(DemoUserCreateRequest request) {
        if (request.getUserId() == null || request.getUserId().isBlank()) {
            throw new IllegalArgumentException("userId is required");
        }
        userProfileRepository.findByUserId(request.getUserId()).ifPresent(profile -> {
            throw new IllegalArgumentException("User already exists: " + request.getUserId());
        });
        UserProfile profile = new UserProfile(
            request.getUserId(),
            request.getNickname(),
            null,
            request.getMemberLevel(),
            request.getRiskLevel()
        );
        userProfileRepository.insert(profile);
        UserPreference preference = new UserPreference(
            request.getUserId(),
            request.getPreferredCategories(),
            request.getPreferredDelivery(),
            request.getBudgetMin(),
            request.getBudgetMax(),
            request.getInvoiceRequired()
        );
        userPreferenceRepository.insert(preference);
        return new DemoUserResponse(toProfileResponse(profile), toPreferenceResponse(preference));
    }

    private UserProfileResponse toProfileResponse(UserProfile profile) {
        return new UserProfileResponse(profile.getUserId(), profile.getNickname(), profile.getMobile(),
            profile.getMemberLevel(), profile.getRiskLevel());
    }

    private UserPreferenceResponse toPreferenceResponse(UserPreference preference) {
        return new UserPreferenceResponse(preference.getUserId(), preference.getPreferredCategories(),
            preference.getPreferredDelivery(), preference.getBudgetMin(), preference.getBudgetMax(),
            preference.getInvoiceRequired());
    }
}
