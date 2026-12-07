
package com.helpconnect.model;

public class AssistanceRequest {

    private int id;
    private Beneficiary beneficiary;
    private String category;
    private String description;
    private String status;
    private Volunteer assignedVolunteer;
    private Organization approvedBy;

    // Constructor
    public AssistanceRequest(int id, Beneficiary beneficiary,String category, String description) {

        if (beneficiary == null) {
            throw new IllegalArgumentException(
                "A request must have a beneficiary."
            );
        }

        this.id = id;
        this.beneficiary = beneficiary;
        this.category = category;
        this.description = description;
        this.status = "PENDING_APPROVAL";
        this.assignedVolunteer = null;
        this.approvedBy = null;
    }

    // Getters
    public int getId() {
        return id;}

    public Beneficiary getBeneficiary() {
        return beneficiary;}

    public String getCategory() {
        return category;}

    public String getDescription() {
        return description;}

    public String getStatus() {
        return status;}

    public Volunteer getAssignedVolunteer() {
        return assignedVolunteer;}

    public Organization getApprovedBy() {
        return approvedBy;}

    // Organization approves a request
    public void approveRequest(Organization organization) {

        if (organization == null) {
            throw new IllegalArgumentException("An organization is required.");
        }

        if (!status.equals("PENDING_APPROVAL")) {
            throw new IllegalStateException("Request cannot be approved.");
        }

        approvedBy = organization;
        status = "APPROVED";
    }
    
    // Organization rejects a request
    public void rejectRequest(Organization organization) {

        if (organization == null) {
            throw new IllegalArgumentException(
                "An organization is required for rejection."
            );
        }

        if (!status.equals("PENDING_APPROVAL")) {
            throw new IllegalStateException(
                "Only pending requests can be rejected."
            );
        }

        approvedBy = organization;
        status = "REJECTED";
    }

    // Assign a volunteer to an approved request
    public void assignVolunteer(Volunteer volunteer) {

        if (!status.equals("APPROVED")) {
            throw new IllegalStateException(
                "Only approved requests can be assigned."
            );
        }

        if (volunteer == null) {
            throw new IllegalArgumentException(
                "A volunteer must be selected."
            );
        }
        assignedVolunteer = volunteer;
        status = "IN_PROGRESS";
    }

    // Complete an ongoing request
    public void completeRequest() {
        if (!status.equals("IN_PROGRESS")) {
            throw new IllegalStateException(
                "Only requests in progress can be completed."
            );
        }
        status = "COMPLETED";
    }

    // Display request information
    public void displayRequest() {

        System.out.println("Request ID: " + id);
        System.out.println("Beneficiary: " + beneficiary.getName());
        System.out.println("Category: " + category);
        System.out.println("Description: " + description);
        System.out.println("Status: " + status);

        if (approvedBy != null) {
            System.out.println(
                "Approved by: " + approvedBy.getName()
            );
        }

        if (assignedVolunteer != null) {
            System.out.println(
                "Assigned Volunteer: " + assignedVolunteer.getName()
            );
        }
    }
}
