package com.project.raizPay.operations.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "settlement_payment")
public class SettlementPayment {

    @EmbeddedId
    //(Embedded_id --> Concept --> helps in making Composite Key)
    private SettlementPaymentId id;

    //this will prevent to make new column in this Table (for easy coding purpose)
    //there will be no column names settlement
    @MapsId("settlementId")
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "settlement_id", nullable = false)
    private Settlement settlement;
}
