package com.corporate_app.demo.service;

import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.PublicKey;
import java.security.Signature;
import java.util.Base64;

import org.springframework.stereotype.Service;

import jakarta.annotation.PostConstruct;

@Service
public class CryptoService {

    private KeyPair keypair;

    @PostConstruct
    public void init() throws Exception{
        KeyPairGenerator generator = KeyPairGenerator.getInstance("RSA");
        generator.initialize(2048);
        this.keypair = generator.generateKeyPair();
    }

    public String sign(String data) throws Exception{
        Signature signature= Signature.getInstance("SHA256withRSA");
        signature.initSign(keypair.getPrivate());
        signature.update(data.getBytes());
        return Base64.getEncoder().encodeToString(signature.sign());
    }

    public PublicKey getPublicKey() {
        return this.keypair.getPublic();
    }
}
