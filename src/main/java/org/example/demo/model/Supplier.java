package org.example.demo.model;

public class Supplier {
    private long id;
    private String name;
    private String descriptions;
    private String contact;

    public Supplier() {}

    public Supplier(String name, String descriptions, String contact) {
        this.name = name;
        this.descriptions = descriptions;
        this.contact = contact;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getDescriptions() { return descriptions; }
    public void setDescriptions(String descriptions) { this.descriptions = descriptions; }

    public String getContact() { return contact; }
    public void setContact(String contact) { this.contact = contact; }
}
