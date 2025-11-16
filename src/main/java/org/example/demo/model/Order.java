package org.example.demo.model;

import java.util.Date;

public class Order {
    private long id;
    private long cartId;
    private long customerId;
    private Date purchaseDate;
    private double overall;
    private double taxVat;
    private long salesStaffId;

    public Order() {}

    public Order(long cartId, long customerId, double overall, double taxVat, long salesStaffId) {
        this.cartId = cartId;
        this.customerId = customerId;
        this.overall = overall;
        this.taxVat = taxVat;
        this.salesStaffId = salesStaffId;
        this.purchaseDate = new Date();
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getCartId() { return cartId; }
    public void setCartId(long cartId) { this.cartId = cartId; }

    public long getCustomerId() { return customerId; }
    public void setCustomerId(long customerId) { this.customerId = customerId; }

    public Date getPurchaseDate() { return purchaseDate; }
    public void setPurchaseDate(Date purchaseDate) { this.purchaseDate = purchaseDate; }

    public double getOverall() { return overall; }
    public void setOverall(double overall) { this.overall = overall; }

    public double getTaxVat() { return taxVat; }
    public void setTaxVat(double taxVat) { this.taxVat = taxVat; }

    public long getSalesStaffId() { return salesStaffId; }
    public void setSalesStaffId(long salesStaffId) { this.salesStaffId = salesStaffId; }
}
