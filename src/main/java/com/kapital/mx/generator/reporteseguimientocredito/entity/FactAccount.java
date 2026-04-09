package com.kapital.mx.generator.reporteseguimientocredito.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "fact_account")
public class FactAccount {

    @Id
    @Column(name = "ide")
    private Long ide;

    @Column(name = "card_account_id")
    private String cardAccountId;

    @Column(name = "customer_id")
    private String customerId;

    @Column(name = "product_id")
    private String productId;

    @Column(name = "days_on_default")
    private Integer daysOnDefault;

    @Column(name = "total_debt_amount")
    private BigDecimal totalDebtAmount;

    @Column(name = "minimum_payment_amount")
    private BigDecimal minimumPaymentAmount;

    @Column(name = "created_dt")
    private LocalDateTime createdDt;
}
