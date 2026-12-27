package com.nfc.nfcplatform.utils;

import java.security.SecureRandom;
import java.util.Base64;

public class TokenUtils {

    final static Integer NFC_BYTE_SIZE = 8;

    public static String generateNfcToken(){

        byte[] randomBytes = new byte[NFC_BYTE_SIZE];

        SecureRandom secureRandom = new SecureRandom();

        secureRandom.nextBytes(randomBytes);

        return Base64.getUrlEncoder().withoutPadding().encodeToString(randomBytes);
    }

}
