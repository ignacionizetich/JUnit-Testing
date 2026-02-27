package com.LeetcodeJava.classes;

public class StringUtils {

    public boolean isEmpty(String value){
        return value == null || value.trim().isEmpty();
    }

    public String reverse(String value) {

        if (value == null) {
            return null;
        }
        return new StringBuilder(value).reverse().toString();
    }
}
