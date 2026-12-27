package com.nfc.nfcplatform.dto.view;

import com.nfc.nfcplatform.entity.Customer;

public record CustomerView (
    Long id,
    String email,
    String name,
    Long tenantId,
    String tenantCode
    ) {

    public static CustomerView from (Customer customer, String tenantCode){
        return new CustomerView(
                customer.id,
                customer.email,
                customer.name,
                customer.tenantId,
                tenantCode
        );
    }

}
