package com.nfc.nfcplatform.repository;

import com.nfc.nfcplatform.entity.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository <Customer, Long> {
    Customer findByEmailAndTenantId(String email, Long tenantCode);
}
