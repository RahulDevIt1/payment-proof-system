package com.corporate_app.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TransactionRequest {

    private String corporateId;
    private double amount;
    private String currency;
    private long timestamp;
    private String transactionId;
    private String signature;
}
