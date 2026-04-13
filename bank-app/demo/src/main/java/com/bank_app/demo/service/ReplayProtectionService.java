package com.bank_app.demo.service;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.springframework.stereotype.Service;

@Service
public class ReplayProtectionService {

    private final Map<String,Long> processedTxns = new ConcurrentHashMap<>();
    private static final long ALLOWED_WINDOW= 10*60*1000;

    public boolean isReplay(String txnRef,long timestamp){
        long now = System.currentTimeMillis();

        if(now-timestamp>ALLOWED_WINDOW){
            return true;
        }
        if(processedTxns.containsKey(txnRef)){
            return true;
        }
        processedTxns.put(txnRef,now);
        return false;
    }
}
