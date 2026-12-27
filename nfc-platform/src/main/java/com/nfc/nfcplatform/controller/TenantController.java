package com.nfc.nfcplatform.controller;

import com.nfc.nfcplatform.dto.request.CreateTenantRequest;
import com.nfc.nfcplatform.service.TenantService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/tenants")
public class TenantController {

    final TenantService tenantService;

    public TenantController(TenantService tenantService){
        this.tenantService = tenantService;
    }

    @PostMapping
    public ResponseEntity<CreateTenantRequest> createTenant(@RequestBody CreateTenantRequest createTenantRequest){
        tenantService.createTenant(createTenantRequest);
        return ResponseEntity.ok().build();
    }
}
