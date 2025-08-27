package com.oglcn.bank.customer.domain.core.entity;

public class ContactInformation {

    private String email;
    private String phoneNumber;

    public ContactInformation(String email, String phoneNumber) {
        this.email = email;
        this.phoneNumber = phoneNumber;
    }

    public ContactInformation(){

    }


     void isValidPhoneNumber(){

        if(this.phoneNumber == null){
            throw new IllegalArgumentException("Phone number cannot be null.");
        }

        if (!this.phoneNumber.matches("^\\d{10}$")) {
            throw new IllegalArgumentException("Phone number must contain exactly 10 digits and only numbers.");
        }
    }

      void isValidEmail(){

        if(this.email == null){
            throw new IllegalArgumentException("Email cannot be null.");
        }

        String email = this.email;

        if (!email.contains("@")) {
            throw new IllegalArgumentException("Invalid email format. Email must contain '@' symbol.");
        }
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}
