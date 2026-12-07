package com.helpconnect.model;

public class Beneficiary extends User {
	private String address;
	public Beneficiary(int id, String name,String email, String address) {
		super(id, name, email);
		this.address = address;
	}
	 public String getAddress() {
	        return address;
	 }

	 public void setAddress(String address) {
	        this.address = address;
	    }

	    @Override
	    public void displayInfo() {
	        System.out.println("Beneficiary Information");
	        System.out.println("ID: " + getId());
	        System.out.println("Name: " + getName());
	        System.out.println("Email: " + getEmail());
	        System.out.println("Address: " + address);
	    }
}
