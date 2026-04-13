package com.aggregator_app.demo.Utils;

import com.aggregator_app.demo.model.CorporateTransactionRequest;

public class SignatureUtil {

    public static String buildDataString(CorporateTransactionRequest req){
        return req.getCorporateId()+"|"+
        req.getAmount()+"|"+
        req.getCurrency()+"|"+
        req.getTimestamp()+"|"+
        req.getTransactionId();
    }

}
