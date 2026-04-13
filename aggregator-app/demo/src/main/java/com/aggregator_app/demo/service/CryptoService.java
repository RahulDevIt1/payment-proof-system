package com.aggregator_app.demo.service;

import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

import org.springframework.stereotype.Service;

@Service
public class CryptoService {
    public boolean verify(String data, String signatureStr, PublicKey publicKey) throws Exception {
        try{
        Signature signature = Signature.getInstance("SHA256withRSA");
        signature.initVerify(publicKey);
        signature.update(data.getBytes());

        byte[] sigBytes = Base64.getDecoder().decode(signatureStr);
        return signature.verify(sigBytes);
        }
        catch(Exception e){
            return false;
        }
    }

}
