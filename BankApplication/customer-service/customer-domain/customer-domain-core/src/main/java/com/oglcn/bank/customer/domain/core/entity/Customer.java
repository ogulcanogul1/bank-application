package com.oglcn.bank.customer.domain.core.entity;

import com.oglcn.bank.entity.AggregateRoot;
import com.oglcn.bank.valueobject.CustomerId;
import com.oglcn.bank.valueobject.CustomerStatus;

import java.time.ZonedDateTime;
import java.util.UUID;


public class Customer extends AggregateRoot<CustomerId> {

    private String firstName;
    private String lastName;

    private Address address;
    private ContactInformation contactInformation;

    private ZonedDateTime createdAt;
    private CustomerStatus customerStatus;

    private void setIdentityAndState(ZonedDateTime createdAt, CustomerStatus customerStatus) {
        this.createdAt = createdAt;
        this.customerStatus = customerStatus;
    }

    public Customer(UUID customerId,String firstName, String lastName, Address address, ContactInformation contactInformation, ZonedDateTime createdAt, CustomerStatus customerStatus) {
        super.setId(new CustomerId(customerId));
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.contactInformation = contactInformation;
        this.createdAt = createdAt;
        this.customerStatus = customerStatus;
    }

    public ZonedDateTime getCreatedAt() {
        return createdAt;
    }

    public CustomerStatus getCustomerStatus() {
        return customerStatus;
    }

    private Customer (Builder builder) {
        super.setId(builder.id);
        firstName = builder.firstName;
        lastName = builder.lastName;
        address = builder.address;
        contactInformation = builder.contactInformation;
    }

    public void initializeCustomer(){
        super.setId(new CustomerId(UUID.randomUUID()));
        this.createdAt = ZonedDateTime.now();
        this.customerStatus = CustomerStatus.ACTIVE;
    }

    public void validateCustomer(){
        validateName();
        validateAddress();
        validateContactInformation();
    }

    private void validateName() {
        if (this.getFirstName() == null || this.getFirstName().isEmpty()) {
            throw new IllegalArgumentException("First name cannot be null or empty.");
        }
        if (this.getLastName() == null || this.getLastName().isEmpty()) {
            throw new IllegalArgumentException("Last name cannot be null or empty.");
        }

        String regex = "^[A-Za-z]+$";

        if (!this.getFirstName().matches(regex)) {
            throw new IllegalArgumentException("First name can only contain letters.");
        }


        if (!this.getLastName().matches(regex)) {
            throw new IllegalArgumentException("Last name can only contain letters.");
        }
    }

    private void validateAddress(){
        if(this.getAddress() == null){
            throw new IllegalArgumentException("Address cannot be null.");
        }
        this.getAddress().validateAddress();
    }

    private void validateContactInformation(){
        if(this.getContactInformation() == null){
            throw new IllegalArgumentException("Contact Information cannot be null.");
        }
        this.contactInformation.isValidEmail();
        this.contactInformation.isValidPhoneNumber();
    }


    public void inactiveCustomer(){
        if(this.customerStatus == CustomerStatus.INACTIVE){
            throw new IllegalStateException("Customer is already inactive.");
        }
        this.customerStatus = CustomerStatus.INACTIVE;
    }

    public void activeCustomer(){
        if (this.customerStatus == CustomerStatus.ACTIVE) {
            throw new IllegalStateException("Customer is already active.");
        }
        if(this.customerStatus == CustomerStatus.CLOSED){
            throw new IllegalStateException("Closed customer cannot be activated.");
        }
        this.customerStatus = CustomerStatus.ACTIVE;
    }

    public void closeCustomer(){
        if(this.customerStatus == CustomerStatus.CLOSED){
            throw new IllegalStateException("Customer is already closed.");
        }

        if(!(this.customerStatus == CustomerStatus.INACTIVE)){
            throw new IllegalStateException("Customer is not inactive.");
        }
        this.customerStatus = CustomerStatus.CLOSED;
    }

    public void updateContactInformation(ContactInformation newContactInformation) {
        if(newContactInformation == null){
            throw new IllegalArgumentException("Contact Information cannot be null.");
        }
        newContactInformation.isValidEmail();
        newContactInformation.isValidPhoneNumber();
        this.contactInformation = newContactInformation;
    }

    public void updateAddress(Address newAddress) {
        if(newAddress == null){
            throw new IllegalArgumentException("Address cannot be null.");
        }
        newAddress.validateAddress();
        this.address = newAddress;
    }

    public String getFirstName() {
        return firstName;
    }
    public String getLastName() {
        return lastName;
    }
    public Address getAddress() {
        return address;
    }

    public ContactInformation getContactInformation() {
        return contactInformation;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static final class Builder {
        private String firstName;
        private String lastName;
        private Address address;
        private ContactInformation contactInformation;
        private CustomerId id;

        private Builder() {
        }

        public Builder withFirstName(String firstName) {
            this.firstName = firstName;
            return this;
        }

        public Builder withLastName(String lastName) {
            this.lastName = lastName;
            return this;
        }

        public Builder withAddress(Address address) {
            this.address = address;
            return this;
        }

        public Builder withContactInformation(ContactInformation contactInformation) {
            this.contactInformation = contactInformation;
            return this;
        }

        public Builder withId(CustomerId id) {
            this.id = id;
            return this;
        }

        public Customer build() {
            // Nesne oluşturulmadan önce burada doğrulamalar yapılabilir.
            return new Customer(this);
        }
    }
}
