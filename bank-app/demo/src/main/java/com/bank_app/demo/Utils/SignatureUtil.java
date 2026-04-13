package com.bank_app.demo.Utils;

import com.bank_app.demo.model.AggregatorTransactionRequest;

public class SignatureUtil {

    public static String buildDataString(AggregatorTransactionRequest req){
        return req.getClientId()+"|"+
        req.getTxnAmount()+"|"+
        req.getTxnCurrency()+"|"+
        req.getTime()+"|"+
        req.getTxnRef();
    }

}
