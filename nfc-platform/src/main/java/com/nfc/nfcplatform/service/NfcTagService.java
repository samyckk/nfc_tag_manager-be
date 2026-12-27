package com.nfc.nfcplatform.service;

import com.nfc.nfcplatform.dto.request.CreateNfcTagRequest;
import com.nfc.nfcplatform.dto.view.NfcTagView;
import com.nfc.nfcplatform.entity.Customer;
import com.nfc.nfcplatform.entity.NfcTag;
import com.nfc.nfcplatform.entity.Tenant;
import com.nfc.nfcplatform.exception.CustomerException;
import com.nfc.nfcplatform.exception.NfcTagException;
import com.nfc.nfcplatform.repository.CustomerRepository;
import com.nfc.nfcplatform.repository.NfcTagRepository;
import com.nfc.nfcplatform.repository.TenantRepository;
import com.nfc.nfcplatform.utils.TokenUtils;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class NfcTagService {

    final NfcTagRepository nfcTagRepository;
    final TenantRepository tenantRepository;
    final CustomerRepository customerRepository;

    public NfcTagService(NfcTagRepository nfcTagRepository, TenantRepository tenantRepository, CustomerRepository customerRepository){
        this.nfcTagRepository = nfcTagRepository;
        this.tenantRepository = tenantRepository;
        this.customerRepository = customerRepository;
    }

    public NfcTagView createNfcTag(Long customerId, String tenantCode){
        validateCreateNfcTagRequest(customerId, tenantCode);

        Tenant tenant = tenantRepository.findByTenantCode(tenantCode).orElseThrow(
                () -> new NfcTagException(String.format("Tenant Id not found for: %s", tenantCode)
        ));

        Customer customer = customerRepository.findById(customerId).orElseThrow(
                () -> new CustomerException(String.format("Customer not found for customer Id: %s", customerId)
        ));

        String nfcToken = TokenUtils.generateNfcToken();

        NfcTag newNfcTag = new NfcTag();
        newNfcTag.customerId= customer.id;
        newNfcTag.tenantId = tenant.id;
        newNfcTag.nfcToken = nfcToken;

        NfcTag saved = nfcTagRepository.save(newNfcTag);

        return NfcTagView.from(saved);
    }

    public void validateCreateNfcTagRequest(Long customerId, String tenantCode){
        if (customerId == null) {
            throw  new NfcTagException(String.format("Customer Id is not present for customerId: %s", customerId));
        } else if (tenantCode.isBlank()) {
            throw  new NfcTagException(String.format("Tenant Code is not present for tenantCode: %s", tenantCode));
        }
    }
}
