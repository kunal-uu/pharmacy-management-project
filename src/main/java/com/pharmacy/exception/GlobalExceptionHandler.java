package com.pharmacy.exception;

public class GlobalExceptionHandler {

    public static void handleException(Exception e) {
        System.out.println(e.getMessage());
    }
}
