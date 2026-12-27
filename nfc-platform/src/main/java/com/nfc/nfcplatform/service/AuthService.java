package com.nfc.nfcplatform.service;

import com.nfc.nfcplatform.dto.request.LoginRequest;
import com.nfc.nfcplatform.dto.view.TenantView;
import com.nfc.nfcplatform.entity.Tenant;
import com.nfc.nfcplatform.exception.AuthException;
import com.nfc.nfcplatform.repository.TenantRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class AuthService {

    final TenantRepository tenantRepository;

    public AuthService (TenantRepository tenantRepository){
        this.tenantRepository = tenantRepository;
    }

    public TenantView loginTenant(LoginRequest request){

        validateLoginRequest(request);

        Tenant tenant = tenantRepository.findByEmail(request.email()).orElseThrow(
                () -> new AuthException("Tenant is not present for email")
        );
        if(!tenant.passwordHash.equals(request.password())){
            throw new AuthException(String.format("Incorrect password entered for tenant email %s", request.email()));
        }

        return TenantView.from(tenant);
    }

    public void validateLoginRequest(LoginRequest request){
        if (request == null){
            throw new AuthException("Login request is null");
        } else if (request.email().isBlank()) {
            throw new AuthException("Login email is blank");
        } else if (request.password().isBlank()) {
            throw new AuthException("Login Password is blank");
        }
    }

}
