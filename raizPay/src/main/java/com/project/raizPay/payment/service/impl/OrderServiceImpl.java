package com.project.raizPay.payment.service.impl;

import com.project.raizPay.common.enums.OrderStatus;
import com.project.raizPay.common.exception.DuplicateResourceException;
import com.project.raizPay.payment.dto.request.CreateOrderRequest;
import com.project.raizPay.payment.dto.response.OrderResponse;
import com.project.raizPay.payment.entity.OrderRecord;
import com.project.raizPay.payment.repository.OrderRepository;
import com.project.raizPay.payment.service.OrderService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;

    //if the value is present in application.yaml then okay
    //else it  will use the default here --> 30 minutes
    @Value("${payment.order.default-order-expiry-minutes:30}")
    private int defaultOrderExpiryMinutes;

    @Override
    public OrderResponse create(UUID merchantId, CreateOrderRequest request) {
        if (request.receipt() != null && orderRepository.existsByMerchantIdAndReceipt(merchantId, request.receipt())) {
            throw new DuplicateResourceException("ORDER_RECEIPT_DU[LICATE", "Order with receipt already exists: " + request.receipt());
        }

        OrderRecord order = OrderRecord.builder()
                .receipt(request.receipt())
                .amount(request.amount())
                .notes(request.notes())
                .merchantId(merchantId)
                .orderStatus(OrderStatus.CREATED)
                .expiresAt(request.expiresAt() != null ? request.expiresAt() :
                        LocalDateTime.now().plusMinutes(defaultOrderExpiryMinutes))
                .build();
        order = orderRepository.save(order);

        return new OrderResponse(order.getId(),
                order.getMerchantId(),
                order.getReceipt(), order.getAmount(),
                order.getOrderStatus(), order.getAttempts(),
                order.getNotes(), order.getExpiresAt(),
                null);
    }
}
