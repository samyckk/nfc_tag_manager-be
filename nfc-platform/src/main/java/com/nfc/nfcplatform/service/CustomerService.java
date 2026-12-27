package com.nfc.nfcplatform.service;

import com.nfc.nfcplatform.dto.request.CreateCustomerRequest;
import com.nfc.nfcplatform.dto.response.CustomerResponse;
import com.nfc.nfcplatform.dto.view.CustomerView;
import com.nfc.nfcplatform.dto.view.NfcTagView;
import com.nfc.nfcplatform.entity.Customer;
import com.nfc.nfcplatform.entity.Tenant;
import com.nfc.nfcplatform.exception.CustomerException;
import com.nfc.nfcplatform.exception.TenantException;
import com.nfc.nfcplatform.repository.CustomerRepository;
import com.nfc.nfcplatform.repository.TenantRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;


@Slf4j
@Service
public class CustomerService {

    final CustomerRepository customerRepository;
    final TenantRepository tenantRepository;
    final NfcTagService nfcTagService;

    public CustomerService(CustomerRepository customerRepository, TenantRepository tenantRepository,
                           NfcTagService nfcTagService){
        this.customerRepository = customerRepository;
        this.tenantRepository = tenantRepository;
        this.nfcTagService = nfcTagService;
    }

    public CustomerResponse createCustomer(CreateCustomerRequest request){

        validateCreateCustomerRequest(request);

        Tenant tenant = tenantRepository.findByTenantCode(request.tenantCode()).orElseThrow(
                () -> new TenantException(String.format("Tenant is not present with Tenant code: %s", request.tenantCode()))
        );

        Customer customer = customerRepository.findByEmailAndTenantId(request.email(), tenant.id);

        if(customer != null){
            throw new CustomerException(String.format("Customer already present with email: %s for tenant code: %s", request.email(), request.tenantCode()));
        }

        Customer newCustomer = new Customer();
        newCustomer.email = request.email();
        newCustomer.passwordHash = request.password();
        newCustomer.name = request.name();
        newCustomer.tenantId = tenant.id;

        Customer saved = customerRepository.save(newCustomer);

        // Create Nfc Tag
        NfcTagView generatedNfcTag = nfcTagService.createNfcTag(saved.id, tenant.tenantCode);

        return CustomerResponse.from(CustomerView.from(saved, tenant.tenantCode), generatedNfcTag);
    }

    public void validateCreateCustomerRequest(CreateCustomerRequest request){
        if(request == null){
            throw new CustomerException("Request to create tenant is null");
        } else if(request.email().isBlank()){
            log.error("Email of tenant should be present");
            throw new CustomerException("Email of tenant should be present");
        } else if(request.name().isBlank()){
            log.error("Name of Tenant should be present");
            throw new CustomerException("Name of tenant should be present");
        } else if (request.tenantCode().isBlank()) {
            log.error("Tenant Code should be present");
            throw new CustomerException("Tenant Code of tenant should be present");
        } else if (request.password().isBlank()) {
            log.error("Password must be set for creating tenant");
            throw new CustomerException("Password of tenant should be present");
        }
    }
}
