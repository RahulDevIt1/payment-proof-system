package com.aggregator_app.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.aggregator_app.demo.Utils.SignatureUtil;
import com.aggregator_app.demo.controller.AggregatorController;
import com.aggregator_app.demo.model.AggregatorTransactionRequest;
import com.aggregator_app.demo.model.CorporateTransactionRequest;

@Service
public class AggregatorService {
   @Autowired
    private CryptoService cryptoService;

    @Autowired
    private PublicKeyService publicKeyService;

    @Autowired
    private RestTemplate restTemplate;


    private static final String BANK_URL="http://bank-app:8083/bank/verify";

    private static final Logger log = LoggerFactory.getLogger(AggregatorController.class);

    public String processTransaction(CorporateTransactionRequest req) throws Exception {

        String data = SignatureUtil.buildDataString(req);

        boolean valid = cryptoService.verify(data, req.getSignature(), publicKeyService.getPublicKey());

        if(!valid){
            log.warn("Invalid signature for txnId={}", req.getTransactionId());
            return "Rejected at Aggregator: Invalid Signature";
        }
        AggregatorTransactionRequest aggregatorReq = new AggregatorTransactionRequest(
            req.getCorporateId(),
            req.getAmount(),
            req.getCurrency(),
            req.getTimestamp(),
            req.getTransactionId(),
            req.getSignature()
        );
       // aggregatorReq.setTxnAmount(500);
       log.info("Forwarding txnRef={} to bank", req.getTransactionId());
       return restTemplate.postForObject(BANK_URL, aggregatorReq,String.class); 

}
}
