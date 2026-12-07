package com.helpconnect.service;
import java.util.ArrayList;
import com.helpconnect.model.*;
public class HelpConnectManager {
    // Lists that store the platform's data
    private ArrayList<User> users;
    private ArrayList<AssistanceRequest> requests;
    private ArrayList<Donation> donations;

    // Constructor
    public HelpConnectManager() {
        users = new ArrayList<>();
        requests = new ArrayList<>();
        donations = new ArrayList<>();
    }

    // Add users
    public void addUser(User user) {
        if (user == null) {
            throw new IllegalArgumentException("User cannot be null.");
        }

        users.add(user);
    }

    // Add assistance requests
    public void addRequest(AssistanceRequest request) {
        if (request == null) {
            throw new IllegalArgumentException("Request cannot be null.");
        }

        requests.add(request);
    }

    // Add donations
    public void addDonation(Donation donation) {
        if (donation == null) {
            throw new IllegalArgumentException("Donation cannot be null.");
        }

        donations.add(donation);
    }

    // Get the stored data
    public ArrayList<User> getUsers() {
        return new ArrayList<>(users);
    }

    public ArrayList<AssistanceRequest> getRequests() {
        return new ArrayList<>(requests);
    }

    public ArrayList<Donation> getDonations() {
        return new ArrayList<>(donations);
    }

    // Find a request using its ID
    public AssistanceRequest findRequestById(int id) {

        for (AssistanceRequest request : requests) {
            if (request.getId() == id) {
                return request;
            }
        }

        return null;
    }

    // Display all users
    public void displayUsers() {
        for (User user : users) {
            user.displayInfo();
            System.out.println("----------------");
        }
    }

    // Display all requests
    public void displayRequests() {
        for (AssistanceRequest request : requests) {
            request.displayRequest();
            System.out.println("----------------");
        }
    }

    // Display all donations
    public void displayDonations() {
        for (Donation donation : donations) {
            donation.displayDonation();
            System.out.println("----------------");
        }
    }
}
