package com.nfc.nfcplatform.controller;

import com.nfc.nfcplatform.dto.request.CreateCustomerRequest;
import com.nfc.nfcplatform.dto.response.CustomerResponse;
import com.nfc.nfcplatform.dto.view.CustomerView;
import com.nfc.nfcplatform.service.CustomerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }

    @PostMapping
    public ResponseEntity<CustomerResponse> createCustomer (@RequestBody CreateCustomerRequest createCustomerRequest){
        CustomerResponse savedCustomerResponse = customerService.createCustomer(createCustomerRequest);
        return ResponseEntity.ok(savedCustomerResponse);
    }

}
