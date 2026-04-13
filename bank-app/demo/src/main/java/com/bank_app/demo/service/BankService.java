package com.bank_app.demo.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bank_app.demo.Utils.SignatureUtil;
import com.bank_app.demo.model.AggregatorTransactionRequest;

@Service
public class BankService {
@Autowired
    private CryptoService cryptoService;

    @Autowired
    private PublicKeyService publicKeyService;

    @Autowired
    private ReplayProtectionService replayProtectionService;

    private static final Logger log = LoggerFactory.getLogger(BankService.class);


      public String processTransaction(AggregatorTransactionRequest req) throws Exception {

        // Step 1: Replay check
        if (replayProtectionService.isReplay(req.getTxnRef(), req.getTime())) {
            log.warn("Replay attack detected for txnRef={}", req.getTxnRef());
            return "Rejected: Replay or Expired Transaction";
        }

        // Step 2: Build canonical data
        String data = SignatureUtil.buildDataString(req);

        // Step 3: Verify signature
        boolean valid = cryptoService.verify(
                data,
                req.getSignature(),
                publicKeyService.getPublicKey()
        );

        log.info("Signature validation result for txnRef={} = {}", req.getTxnRef(), valid);

        if (!valid) {
            log.warn("Invalid signature for txnRef={}", req.getTxnRef());
            return "Rejected: Invalid Signature";
        }

        // Step 4: Success
        log.info("Transaction accepted: txnRef={}", req.getTxnRef());

        return "Transaction Accepted";
    }
}



    

    

   

