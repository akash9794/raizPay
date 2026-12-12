package com.project.raizPay.payment.service;

import com.project.raizPay.payment.dto.request.CreateOrderRequest;
import com.project.raizPay.payment.dto.response.OrderResponse;

import java.util.UUID;

public interface OrderService {
    OrderResponse create(UUID merchantId, CreateOrderRequest request);
}
