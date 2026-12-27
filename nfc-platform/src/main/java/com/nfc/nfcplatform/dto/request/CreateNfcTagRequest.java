package com.nfc.nfcplatform.dto.request;

public record CreateNfcTagRequest (
        Long customerId,
        String tenantCode
) {
}
