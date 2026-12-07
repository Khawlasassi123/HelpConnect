package com.helpconnect.model;

public class Volunteer extends User {
    private String availability;

    public Volunteer(int id, String name,String email, String availability) {
    	super(id, name, email);
        this.availability = availability;}

    public String getAvailability() {
        return availability;}

    public void setAvailability(String availability) {
        this.availability = availability;}

    @Override
    public void displayInfo() {
        System.out.println("Volunteer Information");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Availability: " + availability);
    }
}
