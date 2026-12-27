package com.nfc.nfcplatform.dto.response;

import java.time.LocalDateTime;

public record TenantResponse(
        Long id,
        String email,
        String name,
        String tenantCode,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {}
