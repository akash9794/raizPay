package com.project.raizPay.merchant.dto.request;

import com.project.raizPay.common.enums.BusinessType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;


public record MerchantSignupRequest(

        @NotNull(message = "Name is required")
        @Size(max = 100, message = "Name must not be more that 100 characters long")
        String name,

        @Email
        @NotNull(message = "Email is required")
        String email,

        @NotNull(message = "Password is required")
        @Size(min = 8, message = "Password must be at least 8 characters long")
        String password,

        @Size(max = 50, message = "Business name must not be more than 50 characters long")
        String businessName,

        BusinessType businessType
) {


}
