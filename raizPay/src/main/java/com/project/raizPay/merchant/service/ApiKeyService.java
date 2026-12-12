package com.project.raizPay.merchant.service;

import com.project.raizPay.merchant.dto.request.CreateApiKeyRequest;
import com.project.raizPay.merchant.dto.response.ApiKeyCreateResponse;
import com.project.raizPay.merchant.dto.response.ApiKeyResponse;
import jakarta.validation.Valid;

import java.util.List;
import java.util.UUID;

public interface ApiKeyService {

    ApiKeyCreateResponse create(UUID merchantId, CreateApiKeyRequest request);

    List<ApiKeyResponse> listByMerchant(UUID merchantId);

    void revoke(UUID merchantId, UUID keyId);

    ApiKeyCreateResponse rotate(UUID merchantId, UUID keyId);
}
