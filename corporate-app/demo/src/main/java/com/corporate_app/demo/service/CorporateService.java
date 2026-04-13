package com.corporate_app.demo.service;

import java.util.Base64;
import java.util.UUID;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.corporate_app.demo.model.TransactionRequest;
import com.corporate_app.demo.util.SignatureUtil;


@Service
public class CorporateService {

     @Autowired
    private CryptoService cryptoService;

private RestTemplate restTemplate= new RestTemplate();

 private static final String AGGREGATOR_URL =
"http://aggregator-app:8082/aggregator/process";

private static final Logger log = LoggerFactory.getLogger(CorporateService.class);

  public String sendTransaction() throws Exception{
    TransactionRequest req = new TransactionRequest();
    req.setCorporateId("CORP123");
    req.setAmount(1000);
    req.setCurrency("INR");
    req.setTimestamp(System.currentTimeMillis());
    // req.setTimestamp(System.currentTimeMillis()-(15*60*1000));
    req.setTransactionId(UUID.randomUUID().toString());
    //req.setTransactionId("TXN12345");

    String dataString = SignatureUtil.buildDataString(req);
    String signature = cryptoService.sign(dataString);
    req.setSignature(signature);

    log.info("Sending transaction txnId={}", req.getTransactionId());
    return  restTemplate.postForObject(AGGREGATOR_URL, req, String.class);
}

public String getPublicKey() {
    return Base64.getEncoder()
            .encodeToString(cryptoService.getPublicKey().getEncoded());
}


}






