package com.project.raizPay.payment.entity;

import com.project.raizPay.common.entity.Money;
import com.project.raizPay.common.enums.OrderStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "order_record")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class OrderRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID Id;

    //no FK - cross-service boundary
    //Monolithic architecture → Foreign keys between tables are common.
    //Microservices architecture → Store reference IDs across service boundaries instead of creating cross-service foreign keys. why? --> to achieve lose coupling
    @Column(name = "merchant_id", nullable = false)
    private UUID merchantId;

    @Embedded
    private Money amount;

    @Column(length = 100)
    private String receipt;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private OrderStatus orderStatus;

    @Column(nullable = false)
    @Builder.Default
    private Integer attempts = 0;

    //this annotation will help to convert the entered notes of json format to map
    //to save in database
    @JdbcTypeCode((SqlTypes.JSON))
    @Column(columnDefinition = "jsonb")
    private Map<String, Object> notes;

    @Column(nullable = false)
    private LocalDateTime expiresAt;
}
