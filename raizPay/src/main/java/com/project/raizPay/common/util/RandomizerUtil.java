package com.project.raizPay.common.util;

import java.security.SecureRandom;
import java.util.Base64;

public class RandomizerUtil {
    //thread safe --> multiple people can call this method at the same time
    private static final SecureRandom SECURE_RANDOM = new SecureRandom();

    //Base64 [a-z, A-Z, 0-9, -, _] --> 64 in total
    public static String randomBase64(int length) {

        byte[] buf = new byte[length];
        SECURE_RANDOM.nextBytes(buf);
        //[4, 12, 101, -108, ....] --> Range[-128, 127]

        return Base64.getUrlEncoder().withoutPadding().encodeToString(buf);
    }
}
