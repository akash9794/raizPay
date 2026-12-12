package com.project.raizPay.merchant.service;

import com.project.raizPay.merchant.dto.request.MerchantSignupRequest;
import com.project.raizPay.merchant.dto.response.MerchantResponse;

public interface AuthService {
    MerchantResponse signup(MerchantSignupRequest request);
}
