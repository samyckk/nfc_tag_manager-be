package com.nfc.nfcplatform.controller;

import com.nfc.nfcplatform.dto.request.LoginRequest;
import com.nfc.nfcplatform.dto.view.TenantView;
import com.nfc.nfcplatform.service.AuthService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    final AuthService authService;

    public AuthController( AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/tenant")
    public ResponseEntity<TenantView> TenantLogin(@RequestBody LoginRequest tenantLoginRequest){
        TenantView savedTenant = authService.loginTenant(tenantLoginRequest);
        return ResponseEntity.ok(savedTenant);
    }

}
