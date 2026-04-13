package com.corporate_app.demo.util;

import com.corporate_app.demo.model.TransactionRequest;

public class SignatureUtil {

    public static String buildDataString(TransactionRequest req){
        return req.getCorporateId() + "|" + 
                req.getAmount() + "|" + 
                req.getCurrency() + "|" + 
                req.getTimestamp() + "|" + 
                req.getTransactionId();
    }
}
