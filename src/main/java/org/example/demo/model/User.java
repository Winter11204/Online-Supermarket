package org.example.demo.model;

public class User {
    private long id;
    private String phoneNumber;
    private String email;
    private long accountId;
    private long addressId;
    private String role; // 'customer', 'warehouse', etc.

    public User() {}

    public User(String email, long accountId) {
        this.email = email;
        this.accountId = accountId;
    }

    public User(long id, String phoneNumber, String email, long accountId, long addressId) {
        this.id = id;
        this.phoneNumber = phoneNumber;
        this.email = email;
        this.accountId = accountId;
        this.addressId = addressId;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getPhoneNumber() { return phoneNumber; }
    public void setPhoneNumber(String phoneNumber) { this.phoneNumber = phoneNumber; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public long getAccountId() { return accountId; }
    public void setAccountId(long accountId) { this.accountId = accountId; }

    public long getAddressId() { return addressId; }
    public void setAddressId(long addressId) { this.addressId = addressId; }

    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
}
