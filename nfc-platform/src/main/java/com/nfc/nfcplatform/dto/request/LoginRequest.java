package com.nfc.nfcplatform.dto.request;

public record LoginRequest(
        String email,
        String password,
        String tenantCode
) {}