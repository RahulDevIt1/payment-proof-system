package com.corporate_app.demo.Controller;



import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.corporate_app.demo.service.CorporateService;

import io.swagger.v3.oas.annotations.Operation;

@RestController
@RequestMapping("/corporate")
public class CorporateController {

    private static final Logger log = LoggerFactory.getLogger(CorporateController.class);

    @Autowired
    private CorporateService corporateService;

    @Operation(summary = "Send transaction to aggregator")
    @PostMapping("/send")
    public String sendTransaction() throws Exception {
        log.info("Initiating transaction from corporate");
        return corporateService.sendTransaction();
    }

    @Operation(summary = "Used by aggregator and bank to fetch public key")
    @GetMapping("/publicKey")
    public String getPublicKey() {
        return corporateService.getPublicKey();
    }
}


