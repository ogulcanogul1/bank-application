package com.oglcn.bank.customer.domain.core.entity;


public class Address {

    private String city;
    private String street;
    private String postalCode;
    private String addressDetails;


    public Address(){

    }

    void validateAddress(){
        if(this.city == null || this.city.isEmpty()){
            throw new IllegalArgumentException("City cannot be null or empty.");
        }
        if(this.street == null || this.street.isEmpty()){
            throw new IllegalArgumentException("Street cannot be null or empty.");
        }
        if(this.postalCode == null || this.postalCode.isEmpty()){
            throw new IllegalArgumentException("Postal code cannot be null or empty.");
        }
        if(this.addressDetails == null || this.addressDetails.isEmpty()){
            throw new IllegalArgumentException("Address details cannot be null or empty.");
        }
    }


    public String getCity() {
        return city;
    }


    public String getStreet() {
        return street;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public String getAddressDetails() {
        return addressDetails;
    }

    private Address(builder builder){
        this.addressDetails = builder.addressDetails;
        this.city = builder.city;
        this.postalCode = builder.postalCode;
        this.street = builder.street;
    }


    public static final class builder {
        private String city;
        private String street;
        private String postalCode;
        private String addressDetails;

        private builder() {
        }

        public static builder anAddress() {
            return new builder();
        }

        public builder withCity(String city) {
            this.city = city;
            return this;
        }

        public builder withStreet(String street) {
            this.street = street;
            return this;
        }

        public builder withPostalCode(String postalCode) {
            this.postalCode = postalCode;
            return this;
        }

        public builder withAddressDetails(String addressDetails) {
            this.addressDetails = addressDetails;
            return this;
        }

        public Address build() {
            return new Address(this);
        }
    }
}
