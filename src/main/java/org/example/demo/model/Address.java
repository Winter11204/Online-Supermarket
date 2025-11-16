package org.example.demo.model;

public class Address {
    private long id;
    private String commune;
    private String province;

    public Address() {}

    public Address(String commune, String province) {
        this.commune = commune;
        this.province = province;
    }

    public Address(long id, String commune, String province) {
        this.id = id;
        this.commune = commune;
        this.province = province;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getCommune() { return commune; }
    public void setCommune(String commune) { this.commune = commune; }

    public String getProvince() { return province; }
    public void setProvince(String province) { this.province = province; }
}
