package com.nfc.nfcplatform.dto.response;

import com.nfc.nfcplatform.dto.view.CustomerView;
import com.nfc.nfcplatform.dto.view.NfcTagView;

public record CustomerResponse (
        Long customerId,
        Long tenantId,
        String email,
        String name,
        String nfcToken,
        String destination_url
) {
    public static CustomerResponse from(CustomerView customerView, NfcTagView nfcTagView){
        return new CustomerResponse(
                customerView.id(),
                customerView.tenantId(),
                customerView.email(),
                customerView.name(),
                nfcTagView.nfcToken(),
                nfcTagView.destinationUrl()
        );
    }
}
