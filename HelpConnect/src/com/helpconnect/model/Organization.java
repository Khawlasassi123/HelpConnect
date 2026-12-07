package com.helpconnect.model;

public class Organization extends User{
    private String organizationType;

    public Organization(int id, String name,String email, String organizationType) {
    	super(id, name, email);
        this.organizationType = organizationType;}

    public String getOrganizationType() {
        return organizationType;}

    public void setOrganizationType(String organizationType) {
        this.organizationType = organizationType;}

    @Override
    public void displayInfo() {
        System.out.println("Organization Information");
        System.out.println("ID: " + getId());
        System.out.println("Name: " + getName());
        System.out.println("Email: " + getEmail());
        System.out.println("Organization Type: " + organizationType);
    }
}
