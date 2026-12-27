package com.nfc.nfcplatform.dto.view;

import com.nfc.nfcplatform.entity.Tenant;

public record TenantView (
        Long id,
        String email,
        String tenantCode,
        String name
) {
    public static TenantView from (Tenant tenant){
        return new TenantView(
                tenant.id,
                tenant.email,
                tenant.tenantCode,
                tenant.name
        );
    }
}
