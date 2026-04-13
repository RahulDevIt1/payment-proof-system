package com.aggregator_app.demo.service;

import java.security.KeyFactory;
import java.security.PublicKey;
import java.security.spec.X509EncodedKeySpec;
import java.util.Base64;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PublicKeyService {

    private PublicKey publicKey;

   
    public void loadKey() throws Exception{

        RestTemplate restTemplate = new RestTemplate();

        String keyStr = restTemplate.getForObject("http://corporate-app:8080/corporate/publicKey",String.class);
        
        byte[] keyBytes= Base64.getDecoder().decode(keyStr);
        X509EncodedKeySpec spec= new X509EncodedKeySpec(keyBytes);
        KeyFactory kf= KeyFactory.getInstance("RSA");
        publicKey = kf.generatePublic(spec);
    }
     public PublicKey getPublicKey() throws Exception {

        if (publicKey == null) {
            loadKey();
        }

        return publicKey;
    }
}
