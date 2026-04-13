package com.aggregator_app.demo.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aggregator_app.demo.model.CorporateTransactionRequest;
import com.aggregator_app.demo.service.AggregatorService;

import io.swagger.v3.oas.annotations.Operation;


@RestController
@RequestMapping("/aggregator")
public class AggregatorController {

    @Autowired
    private AggregatorService aggregatorService;

    

    

    @Operation(summary = "Receive transaction from corporate and forward to bank ")
    @PostMapping("/process")
    public String process(@RequestBody CorporateTransactionRequest req) throws Exception  {

        return aggregatorService.processTransaction(req);
    }
}
