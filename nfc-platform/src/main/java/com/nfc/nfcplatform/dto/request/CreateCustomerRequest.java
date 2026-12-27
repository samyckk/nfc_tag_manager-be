package com.nfc.nfcplatform.dto.request;

public record CreateCustomerRequest (
        String email,
        String password,
        String name,
        String tenantCode
) {}