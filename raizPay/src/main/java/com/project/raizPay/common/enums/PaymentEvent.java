package com.project.raizPay.common.enums;

public enum PaymentEvent {
    AUTHORIZE_ATTEMPT,
    AUTHORIZE_SUCCESS,
    AUTHORIZE_FAIL,
    CAPTURE_REQUEST,
    CAPTURE_SUCCESS,
    CAPTURE_FAIL,
    CAPTURE_INIT,
    CAPTURE_COMPLETE,
    SETTLE,
    CANCEL,
    CAPTURE_TIMEOUT
}
