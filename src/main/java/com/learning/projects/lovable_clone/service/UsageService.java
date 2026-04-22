package com.learning.projects.lovable_clone.service;

import com.learning.projects.lovable_clone.dto.subscription.PlanLimitsResponse;
import com.learning.projects.lovable_clone.dto.subscription.UsageTodayResponse;
import org.jspecify.annotations.Nullable;
import org.springframework.http.ProblemDetail;

public interface UsageService {

    UsageTodayResponse getTodayUsageofUser(Long userId);

    PlanLimitsResponse getCurrentSubscriptionLimitsOfUser(Long userId);
}
