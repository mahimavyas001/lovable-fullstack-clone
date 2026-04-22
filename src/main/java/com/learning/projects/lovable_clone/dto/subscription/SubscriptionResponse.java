package com.learning.projects.lovable_clone.dto.subscription;

import java.time.Instant;

public record SubscriptionResponse(
        PlanResponse plan,
        String staus,
        Instant periodEnd,
        Long tokensUsedThisCycle
) {
}
