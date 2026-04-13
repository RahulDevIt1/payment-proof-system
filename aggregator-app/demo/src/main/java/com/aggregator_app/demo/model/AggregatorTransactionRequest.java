package com.aggregator_app.demo.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AggregatorTransactionRequest {

    private String clientId;
    private double txnAmount;
    private String txnCurrency;
    private long time;
    private String txnRef;

    private String signature;
}
