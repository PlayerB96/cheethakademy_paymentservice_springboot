package com.example.cheethakademy.service;

import org.springframework.stereotype.Service;
import com.example.cheethakademy.dto.PaymentRequest;

@Service
public class BlockChainService {

    public String sendTransaction(PaymentRequest request) {
        String simulatedTxHash = "HASH-" + System.currentTimeMillis();
        System.out.println("Transaction sent to blockchain: " + simulatedTxHash);
        return simulatedTxHash;
    }
}
