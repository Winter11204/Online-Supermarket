package org.example.demo.model;

public class CartItem {
    private long id;
    private long itemId;
    private String itemName;
    private double retailPrice;
    private long quantity;

    public CartItem() {}

    public CartItem(long itemId, String itemName, double retailPrice, long quantity) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.retailPrice = retailPrice;
        this.quantity = quantity;
    }

    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getItemId() { return itemId; }
    public void setItemId(long itemId) { this.itemId = itemId; }

    public String getItemName() { return itemName; }
    public void setItemName(String itemName) { this.itemName = itemName; }

    public double getRetailPrice() { return retailPrice; }
    public void setRetailPrice(double retailPrice) { this.retailPrice = retailPrice; }

    public long getQuantity() { return quantity; }
    public void setQuantity(long quantity) { this.quantity = quantity; }

    public double getTotal() {
        return retailPrice * quantity;
    }
}
