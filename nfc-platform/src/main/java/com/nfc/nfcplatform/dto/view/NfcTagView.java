package com.nfc.nfcplatform.dto.view;

import com.nfc.nfcplatform.entity.NfcTag;

import java.time.LocalDateTime;

public record NfcTagView (
    Long id,
    Long customerId,
    Long tenant_id,
    String nfcToken,
    String destinationUrl,
    LocalDateTime createdAt,
    LocalDateTime updatedAt
) {
    public static NfcTagView from(NfcTag nfcTag){
        return new NfcTagView(
            nfcTag.id,
            nfcTag.customerId,
            nfcTag.tenantId,
            nfcTag.nfcToken,
            nfcTag.destinationUrl,
            nfcTag.createdAt,
            nfcTag.updatedAt
        );
    }
}
