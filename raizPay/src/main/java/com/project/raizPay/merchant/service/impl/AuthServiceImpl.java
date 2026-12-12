package com.project.raizPay.merchant.service.impl;

import com.project.raizPay.common.enums.MerchantStatus;
import com.project.raizPay.common.enums.UserRole;
import com.project.raizPay.common.exception.DuplicateResourceException;
import com.project.raizPay.merchant.dto.request.MerchantSignupRequest;
import com.project.raizPay.merchant.dto.response.MerchantResponse;
import com.project.raizPay.merchant.entity.AppUser;
import com.project.raizPay.merchant.entity.Merchant;
import com.project.raizPay.merchant.repository.AppUserRepository;
import com.project.raizPay.merchant.repository.MerchantRepository;
import com.project.raizPay.merchant.service.AuthService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
//below annotation: bcz of this, don't need constructor (Resolve the Bean)
@RequiredArgsConstructor
//below annotation provides logging facade
@Slf4j
@Transactional(readOnly = true)
public class AuthServiceImpl implements AuthService {

    private final AppUserRepository appUserRepository;
    private final MerchantRepository merchantRepository;

    @Override
    @Transactional
    public MerchantResponse signup(MerchantSignupRequest request) {
        if (merchantRepository.existsByEmail(request.email())) {
            throw new DuplicateResourceException("DUPLICATE_MERCHANT_EMAIL","Merchant with email already exists: " + request.email());
        }

        Merchant merchant = Merchant
                .builder()
                .businessName(request.businessName())
                .businessType(request.businessType())
                .name(request.name())
                .email(request.email())
                .status(MerchantStatus.PENDING_KYC)
                .build();
        merchant = merchantRepository.save(merchant);

        AppUser appUser = AppUser
                .builder()
                .email(request.email())
                .merchant(merchant)
                .passwordHash(request.password()) //encrypt using Bcrypt
                .role(UserRole.OWNER)
                .build();
        appUserRepository.save(appUser);

        return new MerchantResponse(merchant.getId(), merchant.getName(),
                merchant.getEmail(), merchant.getBusinessName(),
                merchant.getBusinessType(), merchant.getStatus());
    }
}
