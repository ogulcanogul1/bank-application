package com.oglcn.bank.customer.application.service.exception;

public class EmailAlreadyExistsException extends RuntimeException {

    public static String MESSAGE = "Email already exists.";
    public EmailAlreadyExistsException() {
        super(MESSAGE);
    }
}
