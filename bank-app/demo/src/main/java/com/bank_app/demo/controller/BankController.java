package com.bank_app.demo.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.bank_app.demo.model.AggregatorTransactionRequest;
import com.bank_app.demo.service.BankService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/bank")
public class BankController {

    private static final Logger log = LoggerFactory.getLogger(BankController.class);

    @Autowired
    private BankService bankService;

    @Operation(summary = "Verify transaction signature and replay attack")
    @PostMapping("/verify")
    public String verify(@RequestBody AggregatorTransactionRequest req) throws Exception {

        log.info("Received transaction: txnRef={}", req.getTxnRef());

        return bankService.processTransaction(req);
    }
}

