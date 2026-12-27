package com.nfc.nfcplatform.dto.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record CreateTenantRequest (
    String email,
    String password,
    String name,
    String tenantCode
) {}
