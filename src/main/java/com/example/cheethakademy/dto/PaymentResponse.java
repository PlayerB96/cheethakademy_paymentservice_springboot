package com.example.cheethakademy.dto;

public class PaymentResponse {
    private String transactionId;
    private String status;

    public PaymentResponse(String transactionId, String status) {
        this.transactionId = transactionId;
        this.status = status;
    }

    // getters
    public String getTransactionId() { return transactionId; }
    public String getStatus() { return status; }
}
