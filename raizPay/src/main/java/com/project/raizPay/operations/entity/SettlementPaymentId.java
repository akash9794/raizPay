package com.project.raizPay.operations.entity;

import jakarta.persistence.Embeddable;

import java.util.UUID;

//(Embedded_id --> Concept --> helps in making Composite Key)
@Embeddable
public class SettlementPaymentId {

    private UUID settlementId;

    private UUID paymentId;
}
