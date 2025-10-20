package com.example.urlshortener.util;

public class Base62Encoder {
    private static final String BASE62_ALPHABET = "0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz";
    private static final int BASE = 62;

    public static String encode(long id) {
        StringBuilder shortKey = new StringBuilder();

        while (id > 0) {
            int remainder = (int) (id % BASE);
            shortKey.append(BASE62_ALPHABET.charAt(remainder));
            id = id / BASE;
        }

        return shortKey.reverse().toString();
    }
}
