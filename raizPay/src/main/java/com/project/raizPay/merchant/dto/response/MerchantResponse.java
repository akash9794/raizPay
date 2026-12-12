package com.project.raizPay.merchant.dto.response;

import com.project.raizPay.common.enums.BusinessType;
import com.project.raizPay.common.enums.MerchantStatus;
import lombok.Data;

import java.util.UUID;

public record MerchantResponse(
        UUID id,
        String name,
        String email,
        String businessName,
        BusinessType businessType,
        MerchantStatus merchantStatus
) {
}
