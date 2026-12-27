package com.nfc.nfcplatform.repository;

import com.nfc.nfcplatform.entity.NfcTag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NfcTagRepository extends JpaRepository<NfcTag, Long> {
}
