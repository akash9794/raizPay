package com.project.raizPay.merchant.dto.response;

import com.project.raizPay.common.enums.Environment;

import java.time.LocalDateTime;
import java.util.Locale;
import java.util.UUID;

public record ApiKeyResponse(
        UUID id,
        String keyId,
        Environment environment,
        boolean enabled,
        LocalDateTime lastUsedAt,
        LocalDateTime createdAt
) {
}
