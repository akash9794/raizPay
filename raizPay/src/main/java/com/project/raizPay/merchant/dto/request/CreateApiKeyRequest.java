package com.project.raizPay.merchant.dto.request;

import com.project.raizPay.common.enums.Environment;

public record CreateApiKeyRequest(
        Environment environment
) {
}
