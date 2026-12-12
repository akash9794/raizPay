package com.project.raizPay.merchant.repository;

import com.project.raizPay.merchant.entity.ApiKey;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ApiKeyRepository extends JpaRepository<ApiKey, UUID> {
    // findByMerchant_Id --> (_) means --> one step inside this class --> class merchant --> field id
    List<ApiKey> findByMerchant_Id(UUID merchantId);
}
