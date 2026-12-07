
package com.helpconnect;

import com.helpconnect.model.*;
import com.helpconnect.service.HelpConnectManager;

public class testing{

    public static void main(String[] args) {

        // Create the manager
        HelpConnectManager manager = new HelpConnectManager();

        // Create users
        Beneficiary b1 = new Beneficiary(
            1, "Sarah", "sarah@gmail.com", "Tunis"
        );

        Volunteer v1 = new Volunteer(
            2, "Ahmed", "ahmed@gmail.com", "Weekends"
        );

        Organization o1 = new Organization(
            3, "Red Crescent",
            "contact@redcrescent.org", "NGO"
        );

        // Add users to the manager
        manager.addUser(b1);
        manager.addUser(v1);
        manager.addUser(o1);

        // Create and add a request
        AssistanceRequest r1 = new AssistanceRequest(
            101, b1, "School Supplies",
            "Needs notebooks and pens"
        );

        manager.addRequest(r1);

        // Create and add a donation
        Donation d1 = new Donation(
            201, "Local Association", "Notebooks", 50
        );

        manager.addDonation(d1);

        // Display everything
        System.out.println("===== USERS =====");
        manager.displayUsers();

        System.out.println("===== REQUESTS =====");
        manager.displayRequests();

        System.out.println("===== DONATIONS =====");
        manager.displayDonations();

        // Search for a request
        System.out.println("===== SEARCH REQUEST =====");

        AssistanceRequest found =
            manager.findRequestById(101);

        if (found != null) {
            found.displayRequest();
        } else {
            System.out.println("Request not found.");
        }
    }
}
