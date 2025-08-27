package com.oglcn.bank.customer.application.service.exception;

public class PhoneNumberAlreadyExistsException extends RuntimeException {
    public static String MESSAGE = "Phone number already exists.";
    public PhoneNumberAlreadyExistsException() {
        super(MESSAGE);
    }
}
