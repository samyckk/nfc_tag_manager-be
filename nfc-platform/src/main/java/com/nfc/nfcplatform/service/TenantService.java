package com.nfc.nfcplatform.service;

import com.nfc.nfcplatform.dto.request.CreateTenantRequest;
import com.nfc.nfcplatform.entity.Tenant;
import com.nfc.nfcplatform.exception.TenantException;
import com.nfc.nfcplatform.repository.TenantRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class TenantService {

    final TenantRepository tenantRepository;

    public TenantService(TenantRepository tenantRepository){
        this.tenantRepository = tenantRepository;
    }

    public void createTenant(CreateTenantRequest request) {

        validateCreateTenant(request);

        Tenant newTenant = new Tenant();
        newTenant.name = request.name();
        newTenant.email = request.email();
        newTenant.passwordHash = request.password();
        newTenant.tenantCode = request.tenantCode();

        tenantRepository.save(newTenant);
    }

    public void validateCreateTenant(CreateTenantRequest request){

        if(request == null){
            throw new TenantException("Request to create tenant is null");
        } else if(request.email().isBlank()){
            log.error("Email of tenant should be present");
            throw new TenantException("Email of tenant should be present");
        } else if(request.name().isBlank()){
            log.error("Name of Tenant should be present");
            throw new TenantException("Name of tenant should be present");
        } else if (request.tenantCode().isBlank()) {
            log.error("Tenant Code should be present");
            throw new TenantException("Tenant Code of tenant should be present");
        } else if (request.password().isBlank()) {
            log.error("Password must be set for creating tenant");
            throw new TenantException("Password of tenant should be present");
        } else if ((tenantRepository.findByEmail(request.email()).isPresent())) {
            log.error("Email of tenant should be unique");
            throw new TenantException("Email of tenant should be unique");
         }else if ((tenantRepository.findByTenantCode(request.tenantCode()).isPresent())) {
            throw new TenantException("Tenant Code of tenant should be unique");
        }
    }
}
