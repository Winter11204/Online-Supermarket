package org.example.demo.model;

public class Customer {
    private long userId;
    private String fullname;

    public Customer() {}

    public Customer(long userId, String fullname) {
        this.userId = userId;
        this.fullname = fullname;
    }

    public long getUserId() { return userId; }
    public void setUserId(long userId) { this.userId = userId; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }
}
