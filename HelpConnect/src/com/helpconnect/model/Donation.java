package com.helpconnect.model;

public class Donation {
    private int id;
    private String donorName;
    private String item;
    private int quantity;
    private String status;

    public Donation(int id, String donorName,String item, int quantity) {
        if (quantity <= 0) {
            throw new IllegalArgumentException(
                "Donation quantity must be greater than zero.");
        }
        this.id = id;
        this.donorName = donorName;
        this.item = item;
        this.quantity = quantity;
        this.status = "AVAILABLE";
    }

    public int getId() {
        return id;}

    public String getDonorName() {
        return donorName;}

    public String getItem() {
        return item;    }

    public int getQuantity() {
        return quantity;}

    public String getStatus() {
        return status;}

    public void markAsDistributed() {
        this.status = "DISTRIBUTED";}

    public void displayDonation() {
        System.out.println("Donation ID: " + id);
        System.out.println("Donor: " + donorName);
        System.out.println("Item: " + item);
        System.out.println("Quantity: " + quantity);
        System.out.println("Status: " + status);
    }
}
