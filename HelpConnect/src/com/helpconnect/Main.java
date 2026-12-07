
package com.helpconnect;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableModel;

import java.awt.*;
import java.util.ArrayList;

import com.helpconnect.model.*;
import com.helpconnect.service.HelpConnectManager;

public class Main {


    // ---------- APPLICATION DATA ----------

    private static HelpConnectManager manager =
            new HelpConnectManager();

    private static JFrame frame;
    private static JPanel contentPanel;
    private static User currentUser;
    private static String currentRole;
    // ---------- COLORS ----------

    private static final Color NAVY = new Color(25, 39, 58);
    private static final Color BLUE = new Color(52, 120, 190);
    private static final Color BACKGROUND = new Color(245, 247, 250);
    private static final Color TEXT = new Color(40, 50, 65);
    private static final Color GREEN = new Color(46, 150, 105);
    private static final Color ORANGE = new Color(220, 155, 55);

    // ---------- APPLICATION START ----------

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            addSampleData();
            createWindow();

        });
    }

    // ---------- SAMPLE DATA ----------


private static void addSampleData() {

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

    manager.addUser(b1);
    manager.addUser(v1);
    manager.addUser(o1);

    // Request 1: Waiting for organization approval
    AssistanceRequest r1 = new AssistanceRequest(
        101, b1, "Education", "School supplies"
    );

    // Request 2: Approved and completed
    AssistanceRequest r2 = new AssistanceRequest(
        102, b1, "Food", "Food packages"
    );

    r2.approveRequest(o1);
    r2.assignVolunteer(v1);
    r2.completeRequest();

    // Request 3: Approved and in progress
    AssistanceRequest r3 = new AssistanceRequest(
        103, b1, "Clothing", "Winter clothes"
    );

    r3.approveRequest(o1);
    r3.assignVolunteer(v1);

    manager.addRequest(r1);
    manager.addRequest(r2);
    manager.addRequest(r3);

    manager.addDonation(new Donation(
        201, "Local Association", "Notebooks", 50
    ));

    manager.addDonation(new Donation(
        202, "Anonymous Donor", "Food packages", 20
    ));
}

    // ---------- MAIN WINDOW ----------

private static void showLogin() {

    JPanel background = new JPanel(new GridBagLayout());
    background.setBackground(BACKGROUND);

    JPanel loginCard = new JPanel();
    loginCard.setLayout(new BoxLayout(loginCard, BoxLayout.Y_AXIS));
    loginCard.setBackground(Color.WHITE);
    loginCard.setBorder(new EmptyBorder(40, 45, 40, 45));
    loginCard.setPreferredSize(new Dimension(430, 430));

    JLabel logo = new JLabel("HelpConnect");
    logo.setFont(new Font("SansSerif", Font.BOLD, 30));
    logo.setForeground(NAVY);
    logo.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel subtitle = new JLabel(
        "Connecting needs with people who care."
    );
    subtitle.setForeground(Color.GRAY);
    subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel welcome = new JLabel("Welcome back!");
    welcome.setFont(new Font("SansSerif", Font.BOLD, 22));
    welcome.setForeground(TEXT);
    welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

    JTextField emailField = new JTextField();
    emailField.setMaximumSize(new Dimension(340, 42));
    emailField.setFont(new Font("SansSerif", Font.PLAIN, 14));

    JPasswordField passwordField = new JPasswordField();
    passwordField.setMaximumSize(new Dimension(340, 42));
    passwordField.setFont(new Font("SansSerif", Font.PLAIN, 14));

    JButton loginButton = createButton("Log In", BLUE);
    loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    loginButton.setMaximumSize(new Dimension(340, 45));

    loginButton.addActionListener(e -> {

        String email = emailField.getText().trim();

        String password =
            new String(passwordField.getPassword());

        authenticate(email, password);
    });

    loginCard.add(logo);
    loginCard.add(Box.createVerticalStrut(8));
    loginCard.add(subtitle);
    loginCard.add(Box.createVerticalStrut(35));
    loginCard.add(welcome);
    loginCard.add(Box.createVerticalStrut(25));

    loginCard.add(new JLabel("Email address"));
    loginCard.add(Box.createVerticalStrut(6));
    loginCard.add(emailField);

    loginCard.add(Box.createVerticalStrut(18));
    loginCard.add(new JLabel("Password"));
    loginCard.add(Box.createVerticalStrut(6));
    loginCard.add(passwordField);

    loginCard.add(Box.createVerticalStrut(25));
    loginCard.add(loginButton);

    background.add(loginCard);

    frame.setContentPane(background);
    frame.revalidate();
    frame.repaint();
}

private static void authenticate(String email, String password) {

    currentUser = null;
    currentRole = null;

    // Beneficiary account
    if (email.equals("sarah@gmail.com")
            && password.equals("sarah123")) {

        currentRole = "Beneficiary";
    }

    // Volunteer account
    else if (email.equals("ahmed@gmail.com")
            && password.equals("volunteer123")) {

        currentRole = "Volunteer";
    }

    // Organization account
    else if (email.equals("contact@redcrescent.org")
            && password.equals("org123")) {

        currentRole = "Organization";
    }

    // Administrator account
    else if (email.equals("admin@helpconnect.com")
            && password.equals("admin123")) {

        currentRole = "Administrator";
    }

    else {
        showMessage("Invalid email or password.");
        return;
    }

    // Find the corresponding user object
    for (User user : manager.getUsers()) {

        if (user.getEmail().equalsIgnoreCase(email)) {
            currentUser = user;
            break;
        }
    }

    showApplication();
}


private static void showApplication() {

    JPanel sidebar = new JPanel();
    sidebar.setBackground(NAVY);
    sidebar.setPreferredSize(new Dimension(225, 750));
    sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
    sidebar.setBorder(new EmptyBorder(30, 15, 20, 15));

    JLabel logo = new JLabel("HelpConnect");
    logo.setForeground(Color.WHITE);
    logo.setFont(new Font("SansSerif", Font.BOLD, 24));
    logo.setAlignmentX(Component.CENTER_ALIGNMENT);

    JLabel roleLabel = new JLabel(currentRole.toUpperCase());
    roleLabel.setForeground(new Color(180, 200, 220));
    roleLabel.setFont(new Font("SansSerif", Font.BOLD, 11));
    roleLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

    sidebar.add(logo);
    sidebar.add(Box.createVerticalStrut(10));
    sidebar.add(roleLabel);
    sidebar.add(Box.createVerticalStrut(45));

    String[] menu;

    switch (currentRole) {

        case "Beneficiary":
            menu = new String[] {
                "Dashboard", "My Requests", "Submit Request"
            };
            break;

        case "Volunteer":
            menu = new String[] {
                "Dashboard", "Available Requests", "My Tasks"
            };
            break;

        case "Organization":
            menu = new String[] {
                "Dashboard", "Review Requests",
                "Volunteers", "Donations"
            };
            break;

        default:
            menu = new String[] {
                "Dashboard", "Requests", "Beneficiaries",
                "Volunteers", "Organizations", "Donations"
            };
    }

    for (String item : menu) {

        JButton button = new JButton(item);

        button.setMaximumSize(new Dimension(195, 52));
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setForeground(Color.WHITE);
        button.setBackground(NAVY);
        button.setFont(new Font("SansSerif", Font.PLAIN, 14));
        button.setFocusPainted(false);
        button.setBorderPainted(false);
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        button.addActionListener(e -> showPage(item));

        sidebar.add(button);
        sidebar.add(Box.createVerticalStrut(10));
    }

    sidebar.add(Box.createVerticalGlue());

    JButton logoutButton = new JButton("Log Out");
    logoutButton.setMaximumSize(new Dimension(195, 45));
    logoutButton.setAlignmentX(Component.CENTER_ALIGNMENT);
    logoutButton.setForeground(Color.WHITE);
    logoutButton.setBackground(new Color(160, 65, 65));
    logoutButton.setFocusPainted(false);
    logoutButton.setBorderPainted(false);

    logoutButton.addActionListener(e -> {
        currentUser = null;
        currentRole = null;
        showLogin();
    });

    sidebar.add(logoutButton);

    contentPanel = new JPanel(new BorderLayout());
    contentPanel.setBackground(BACKGROUND);
    contentPanel.setBorder(new EmptyBorder(30, 30, 30, 30));

    frame.setContentPane(new JPanel(new BorderLayout()));
    frame.add(sidebar, BorderLayout.WEST);
    frame.add(contentPanel, BorderLayout.CENTER);

    showPage("Dashboard");

    frame.revalidate();
    frame.repaint();
}



public static void createWindow() {

    frame = new JFrame("HelpConnect");
    frame.setSize(1150, 750);
    frame.setMinimumSize(new Dimension(950, 650));
    frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    frame.setLocationRelativeTo(null);

    showLogin();

    frame.setVisible(true);
}

    // ---------- PAGE NAVIGATION ----------


private static void showPage(String page) {

    contentPanel.removeAll();

    switch (page) {

        case "Dashboard":

            if ("Beneficiary".equals(currentRole)) {
                showBeneficiaryHome();
            }
            else if ("Volunteer".equals(currentRole)) {
                showVolunteerHome();
            }
            else if ("Organization".equals(currentRole)) {
                showOrganizationHome();
            }
            else {
                showDashboard();
            }
            break;

        case "My Requests":
            showMyRequests();
            break;

        case "Submit Request":
            addRequest();
            return;

        case "Available Requests":
            showAvailableRequests();
            break;

        case "My Tasks":
            showMyTasks();
            break;

        case "Review Requests":
        case "Requests":
            showRequests();
            break;

        case "Beneficiaries":
            showBeneficiaries();
            break;

        case "Volunteers":
            showVolunteers();
            break;

        case "Organizations":
            showOrganizations();
            break;

        case "Donations":
            showDonations();
            break;
    }

    contentPanel.revalidate();
    contentPanel.repaint();
}

private static void showBeneficiaryHome() {

    JPanel page = createPageLayout(
        "Welcome, " + currentUser.getName() + "!",
        "Here you can request help and follow your assistance."
    );

    int count = 0;

    for (AssistanceRequest r : manager.getRequests()) {
        if (r.getBeneficiary() == currentUser) {
            count++;
        }
    }

    JLabel info = new JLabel(
        "You currently have " + count + " assistance request(s)."
    );

    info.setFont(new Font("SansSerif", Font.PLAIN, 17));

    JButton requestButton = createButton(
        "+ Submit a Request", BLUE
    );

    requestButton.addActionListener(e -> addRequest());

    JPanel center = new JPanel();
    center.setOpaque(false);
    center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

    center.add(info);
    center.add(Box.createVerticalStrut(25));
    center.add(requestButton);

    page.add(center, BorderLayout.CENTER);

    contentPanel.add(page, BorderLayout.CENTER);
}


private static void showVolunteerHome() {

    int available = 0;
    int assigned = 0;

    for (AssistanceRequest r : manager.getRequests()) {

        if (r.getStatus().equals("APPROVED")) {
            available++;
        }

        if (r.getAssignedVolunteer() == currentUser) {
            assigned++;
        }
    }

    JPanel page = createPageLayout(
        "Welcome, " + currentUser.getName() + "!",
        "Thank you for helping your community."
    );

    JLabel info = new JLabel(
        "Available opportunities: " + available
        + "     |     My assigned tasks: " + assigned
    );

    info.setFont(new Font("SansSerif", Font.PLAIN, 16));

    page.add(info, BorderLayout.CENTER);

    contentPanel.add(page, BorderLayout.CENTER);
}


private static void showOrganizationHome() {

    int pending = 0;

    for (AssistanceRequest r : manager.getRequests()) {
        if (r.getStatus().equals("PENDING_APPROVAL")) {
            pending++;
        }
    }

    JPanel page = createPageLayout(
        "Welcome, " + currentUser.getName() + "!",
        "Organization coordination and request management."
    );

    JLabel info = new JLabel(
        "Requests awaiting your review: " + pending
    );

    info.setFont(new Font("SansSerif", Font.PLAIN, 17));

    JButton reviewButton = createButton(
        "Review Requests", BLUE
    );

    reviewButton.addActionListener(
        e -> showPage("Review Requests")
    );

    JPanel center = new JPanel();
    center.setOpaque(false);
    center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));

    center.add(info);
    center.add(Box.createVerticalStrut(25));
    center.add(reviewButton);

    page.add(center, BorderLayout.CENTER);

    contentPanel.add(page, BorderLayout.CENTER);
}


private static void showMyRequests() {

    ArrayList<AssistanceRequest> ownRequests = new ArrayList<>();

    for (AssistanceRequest r : manager.getRequests()) {

        if (r.getBeneficiary() == currentUser) {
            ownRequests.add(r);
        }
    }

    showRequestList(
        "My Requests",
        "Track your requests and see which organization approved them.",
        ownRequests
    );
}


private static void showAvailableRequests() {

    ArrayList<AssistanceRequest> availableRequests =
        new ArrayList<>();

    for (AssistanceRequest r : manager.getRequests()) {

        if (r.getStatus().equals("APPROVED")) {
            availableRequests.add(r);
        }
    }

    showRequestList(
        "Available Opportunities",
        "These requests have been approved by an organization.",
        availableRequests
    );
}


private static void showMyTasks() {

    ArrayList<AssistanceRequest> myTasks =
        new ArrayList<>();

    for (AssistanceRequest r : manager.getRequests()) {

        if (r.getAssignedVolunteer() == currentUser) {
            myTasks.add(r);
        }
    }

    showRequestList(
        "My Tasks",
        "Requests assigned to you.",
        myTasks
    );
}



private static void showRequestList(
        String title,
        String subtitle,
        ArrayList<AssistanceRequest> requests) {

    JPanel page = createPageLayout(title, subtitle);

    String[] columns = {
        "ID", "Beneficiary", "Category",
        "Description", "Status", "Approved / Reviewed By"
    };

    DefaultTableModel model = createTableModel(columns);

    for (AssistanceRequest r : requests) {

        String organizationName = "Not yet reviewed";

        if (r.getApprovedBy() != null) {

            if (r.getStatus().equals("APPROVED")) {
                organizationName = r.getApprovedBy().getName();
            }
            else if (r.getStatus().equals("REJECTED")) {
                organizationName = "Rejected by "
                        + r.getApprovedBy().getName();
            }
        }

        model.addRow(new Object[] {
            r.getId(),
            r.getBeneficiary().getName(),
            r.getCategory(),
            r.getDescription(),
            r.getStatus(),
            organizationName
        });
    }

    JTable table = createTable(model);

    page.add(
        createTablePanel(title, table),
        BorderLayout.CENTER
    );

    contentPanel.add(page, BorderLayout.CENTER);
}


    // ---------- PAGE HEADER ----------

    private static JPanel createHeader(String title, String subtitle) {

        JPanel header = new JPanel();
        header.setOpaque(false);
        header.setLayout(new BoxLayout(header, BoxLayout.Y_AXIS));

        JLabel heading = new JLabel(title);
        heading.setFont(new Font("SansSerif", Font.BOLD, 28));
        heading.setForeground(TEXT);

        JLabel description = new JLabel(subtitle);
        description.setFont(new Font("SansSerif", Font.PLAIN, 14));
        description.setForeground(new Color(110, 120, 135));

        header.add(heading);
        header.add(Box.createVerticalStrut(8));
        header.add(description);

        return header;
    }

    // ---------- DASHBOARD ----------

    private static void showDashboard() {

        JPanel page = new JPanel(new BorderLayout(0, 25));
        page.setOpaque(false);

        page.add(
            createHeader(
                "Welcome to HelpConnect!",
                "Connecting needs with people who care."
            ),
            BorderLayout.NORTH
        );

        // Calculate real statistics

        int totalRequests = manager.getRequests().size();

        int activeVolunteers = 0;

        for (User user : manager.getUsers()) {
            if (user instanceof Volunteer) {
                activeVolunteers++;
            }
        }

        int totalDonations = manager.getDonations().size();

        JPanel cards = new JPanel(new GridLayout(1, 3, 20, 0));
        cards.setOpaque(false);

        cards.add(createCard(
            "Total Requests",
            String.valueOf(totalRequests),
            BLUE
        ));

        cards.add(createCard(
            "Registered Volunteers",
            String.valueOf(activeVolunteers),
            GREEN
        ));

        cards.add(createCard(
            "Total Donations",
            String.valueOf(totalDonations),
            ORANGE
        ));

        // Recent requests table

        String[] columns = {
            "Request", "Category", "Status"
        };

        DefaultTableModel model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        ArrayList<AssistanceRequest> requests =
                manager.getRequests();

        for (AssistanceRequest request : requests) {

            model.addRow(new Object[] {
                request.getDescription(),
                request.getCategory(),
                request.getStatus()
            });
        }

        JTable table = createTable(model);

        JPanel tablePanel = createTablePanel(
            "Recent Assistance Requests",
            table
        );

        JPanel center = new JPanel(new BorderLayout(0, 25));
        center.setOpaque(false);
        center.add(cards, BorderLayout.NORTH);
        center.add(tablePanel, BorderLayout.CENTER);

        page.add(center, BorderLayout.CENTER);

        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ---------- BENEFICIARIES PAGE ----------

    private static void showBeneficiaries() {

        JPanel page = createPageLayout(
            "Beneficiaries",
            "People who need assistance."
        );

        String[] columns = {"ID", "Name", "Email", "Address"};

        DefaultTableModel model = createTableModel(columns);

        for (User user : manager.getUsers()) {

            if (user instanceof Beneficiary) {

                Beneficiary b = (Beneficiary) user;

                model.addRow(new Object[] {
                    b.getId(),
                    b.getName(),
                    b.getEmail(),
                    b.getAddress()
                });
            }
        }

        JTable table = createTable(model);

        JButton addButton = createButton(
            "+ Add Beneficiary", BLUE
        );

        addButton.addActionListener(e -> addBeneficiary());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(addButton);

        page.add(createTablePanel("Registered Beneficiaries", table),
                 BorderLayout.CENTER);

        page.add(bottom, BorderLayout.SOUTH);

        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ---------- VOLUNTEERS PAGE ----------

    private static void showVolunteers() {

        JPanel page = createPageLayout(
            "Volunteers",
            "People offering their time and skills."
        );

        String[] columns = {
            "ID", "Name", "Email", "Availability"
        };

        DefaultTableModel model = createTableModel(columns);

        for (User user : manager.getUsers()) {

            if (user instanceof Volunteer) {

                Volunteer v = (Volunteer) user;

                model.addRow(new Object[] {
                    v.getId(),
                    v.getName(),
                    v.getEmail(),
                    v.getAvailability()
                });
            }
        }

        JTable table = createTable(model);

        JButton addButton = createButton(
            "+ Add Volunteer", GREEN
        );

        addButton.addActionListener(e -> addVolunteer());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(addButton);

        page.add(createTablePanel("Registered Volunteers", table),
                 BorderLayout.CENTER);

        page.add(bottom, BorderLayout.SOUTH);

        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ---------- ORGANIZATIONS PAGE ----------

    private static void showOrganizations() {

        JPanel page = createPageLayout(
            "Organizations",
            "Charities and associations supporting our community."
        );

        String[] columns = {
            "ID", "Name", "Email", "Organization Type"
        };

        DefaultTableModel model = createTableModel(columns);

        for (User user : manager.getUsers()) {

            if (user instanceof Organization) {

                Organization o = (Organization) user;

                model.addRow(new Object[] {
                    o.getId(),
                    o.getName(),
                    o.getEmail(),
                    o.getOrganizationType()
                });
            }
        }

        JTable table = createTable(model);

        JButton addButton = createButton(
            "+ Add Organization", BLUE
        );

        addButton.addActionListener(e -> addOrganization());

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.setOpaque(false);
        bottom.add(addButton);

        page.add(createTablePanel("Registered Organizations", table),
                 BorderLayout.CENTER);

        page.add(bottom, BorderLayout.SOUTH);

        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ---------- REQUESTS PAGE ----------

    private static void showRequests() {

        JPanel page = createPageLayout(
            "Assistance Requests",
            "Manage requests and coordinate volunteer support."
        );

        String[] columns = {
            "ID", "Beneficiary", "Category",
            "Description", "Status", "Volunteer"
        };

        DefaultTableModel model = createTableModel(columns);

        for (AssistanceRequest r : manager.getRequests()) {

            String volunteerName = "Not assigned";

            if (r.getAssignedVolunteer() != null) {
                volunteerName = r.getAssignedVolunteer().getName();
            }

            model.addRow(new Object[] {
                r.getId(),
                r.getBeneficiary().getName(),
                r.getCategory(),
                r.getDescription(),
                r.getStatus(),
                volunteerName
            });
        }

        JTable table = createTable(model);

        JButton addButton = createButton("+ New Request", BLUE);
        JButton assignButton = createButton("Assign Volunteer", GREEN);
        JButton completeButton = createButton("Complete Request", ORANGE);

        addButton.addActionListener(e -> addRequest());

        assignButton.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                showMessage("Please select a request first.");
                return;
            }

            int id = (int) model.getValueAt(row, 0);
            assignVolunteer(id);
        });

        completeButton.addActionListener(e -> {
            int row = table.getSelectedRow();

            if (row == -1) {
                showMessage("Please select a request first.");
                return;
            }

            int id = (int) model.getValueAt(row, 0);
            completeRequest(id);
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(assignButton);
        actions.add(completeButton);

        page.add(createTablePanel("All Assistance Requests", table),
                 BorderLayout.CENTER);

        page.add(actions, BorderLayout.SOUTH);

        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ---------- DONATIONS PAGE ----------

    private static void showDonations() {

        JPanel page = createPageLayout(
            "Donations",
            "Track donated items and their distribution."
        );

        String[] columns = {
            "ID", "Donor", "Item", "Quantity", "Status"
        };

        DefaultTableModel model = createTableModel(columns);

        for (Donation d : manager.getDonations()) {

            model.addRow(new Object[] {
                d.getId(),
                d.getDonorName(),
                d.getItem(),
                d.getQuantity(),
                d.getStatus()
            });
        }

        JTable table = createTable(model);

        JButton addButton = createButton("+ Add Donation", BLUE);

        JButton distributeButton = createButton(
            "Mark as Distributed", GREEN
        );

        addButton.addActionListener(e -> addDonation());

        distributeButton.addActionListener(e -> {

            int row = table.getSelectedRow();

            if (row == -1) {
                showMessage("Please select a donation first.");
                return;
            }

            int id = (int) model.getValueAt(row, 0);

            for (Donation d : manager.getDonations()) {

                if (d.getId() == id) {
                    d.markAsDistributed();
                    break;
                }
            }

            showPage("Donations");
        });

        JPanel actions = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        actions.setOpaque(false);
        actions.add(addButton);
        actions.add(distributeButton);

        page.add(createTablePanel("All Donations", table),
                 BorderLayout.CENTER);

        page.add(actions, BorderLayout.SOUTH);

        contentPanel.add(page, BorderLayout.CENTER);
    }

    // ---------- ADD BENEFICIARY ----------

    private static void addBeneficiary() {

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField address = new JTextField();

        Object[] fields = {
            "Full name:", name,
            "Email:", email,
            "Address:", address
        };

        int result = JOptionPane.showConfirmDialog(
            frame, fields, "Add Beneficiary",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                validateText(name.getText(), email.getText(), address.getText());

                Beneficiary b = new Beneficiary(
                    nextUserId(),
                    name.getText().trim(),
                    email.getText().trim(),
                    address.getText().trim()
                );

                manager.addUser(b);
                showPage("Beneficiaries");

            } catch (IllegalArgumentException ex) {
                showMessage(ex.getMessage());
            }
        }
    }

    // ---------- ADD VOLUNTEER ----------

    private static void addVolunteer() {

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField availability = new JTextField();

        Object[] fields = {
            "Full name:", name,
            "Email:", email,
            "Availability:", availability
        };

        int result = JOptionPane.showConfirmDialog(
            frame, fields, "Add Volunteer",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                validateText(
                    name.getText(),
                    email.getText(),
                    availability.getText()
                );

                Volunteer v = new Volunteer(
                    nextUserId(),
                    name.getText().trim(),
                    email.getText().trim(),
                    availability.getText().trim()
                );

                manager.addUser(v);
                showPage("Volunteers");

            } catch (IllegalArgumentException ex) {
                showMessage(ex.getMessage());
            }
        }
    }

    // ---------- ADD ORGANIZATION ----------

    private static void addOrganization() {

        JTextField name = new JTextField();
        JTextField email = new JTextField();
        JTextField type = new JTextField();

        Object[] fields = {
            "Organization name:", name,
            "Email:", email,
            "Organization type:", type
        };

        int result = JOptionPane.showConfirmDialog(
            frame, fields, "Add Organization",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                validateText(name.getText(), email.getText(), type.getText());

                Organization o = new Organization(
                    nextUserId(),
                    name.getText().trim(),
                    email.getText().trim(),
                    type.getText().trim()
                );

                manager.addUser(o);
                showPage("Organizations");

            } catch (IllegalArgumentException ex) {
                showMessage(ex.getMessage());
            }
        }
    }

    // ---------- ADD REQUEST ----------

    private static void addRequest() {

        ArrayList<Beneficiary> beneficiaries = new ArrayList<>();

        for (User user : manager.getUsers()) {
            if (user instanceof Beneficiary) {
                beneficiaries.add((Beneficiary) user);
            }
        }

        if (beneficiaries.isEmpty()) {
            showMessage("Add a beneficiary before creating a request.");
            return;
        }

        JComboBox<Beneficiary> beneficiaryBox =
                new JComboBox<>(beneficiaries.toArray(new Beneficiary[0]));

        beneficiaryBox.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                    list, value, index, isSelected, cellHasFocus
                );

                if (value instanceof Beneficiary) {
                    setText(((Beneficiary) value).getName());
                }

                return this;
            }
        });

        String[] categories = {
            "Education", "Food", "Clothing",
            "Healthcare", "Other"
        };

        JComboBox<String> categoryBox =
                new JComboBox<>(categories);

        JTextField description = new JTextField();

        Object[] fields = {
            "Beneficiary:", beneficiaryBox,
            "Category:", categoryBox,
            "Description:", description
        };

        int result = JOptionPane.showConfirmDialog(
            frame, fields, "Create Assistance Request",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            if (description.getText().trim().isEmpty()) {
                showMessage("Please enter a description.");
                return;
            }

            AssistanceRequest request = new AssistanceRequest(
                nextRequestId(),
                (Beneficiary) beneficiaryBox.getSelectedItem(),
                (String) categoryBox.getSelectedItem(),
                description.getText().trim()
            );

            manager.addRequest(request);

            if ("Beneficiary".equals(currentRole)) {
                showPage("My Requests");
            } else {
                showPage("Requests");
            }
        }
    }

    // ---------- ASSIGN VOLUNTEER ----------


private static void assignVolunteer(int requestId) {

    // 1. Find the selected request first
    AssistanceRequest request =
            manager.findRequestById(requestId);

    if (request == null) {
        showMessage("Request not found.");
        return;
    }

    // 2. Check whether the organization approved it
    if (!request.getStatus().equals("APPROVED")) {
        showMessage(
            "This request must be approved by an organization "
            + "before assigning a volunteer."
        );
        return;
    }

    // 3. Collect registered volunteers
    ArrayList<Volunteer> volunteers = new ArrayList<>();

    for (User user : manager.getUsers()) {
        if (user instanceof Volunteer) {
            volunteers.add((Volunteer) user);
        }
    }

    if (volunteers.isEmpty()) {
        showMessage("There are no registered volunteers.");
        return;
    }

    // 4. Create volunteer selection box
    JComboBox<Volunteer> volunteerBox =
            new JComboBox<>(volunteers.toArray(new Volunteer[0]));

    volunteerBox.setRenderer(new DefaultListCellRenderer() {
        @Override
        public Component getListCellRendererComponent(
                JList<?> list, Object value, int index,
                boolean isSelected, boolean cellHasFocus) {

            super.getListCellRendererComponent(
                list, value, index, isSelected, cellHasFocus
            );

            if (value instanceof Volunteer) {
                setText(((Volunteer) value).getName());
            }

            return this;
        }
    });

    // 5. Ask the user to select a volunteer
    int result = JOptionPane.showConfirmDialog(
        frame, volunteerBox, "Select Volunteer",
        JOptionPane.OK_CANCEL_OPTION
    );

    if (result == JOptionPane.OK_OPTION) {

        Volunteer selectedVolunteer =
                (Volunteer) volunteerBox.getSelectedItem();

        if (selectedVolunteer != null) {

            try {
                request.assignVolunteer(selectedVolunteer);

                showMessage(
                    "Volunteer successfully assigned!"
                );

            } catch (IllegalStateException e) {
                showMessage(e.getMessage());
            }
        }

        showPage("Requests");
    }
}

    // ---------- COMPLETE REQUEST ----------

    private static void completeRequest(int requestId) {

        AssistanceRequest request =
                manager.findRequestById(requestId);

        if (request != null) {
            request.completeRequest();
        }

        showPage("Requests");
    }

    // ---------- ADD DONATION ----------

    private static void addDonation() {

        JTextField donor = new JTextField();
        JTextField item = new JTextField();
        JTextField quantity = new JTextField();

        Object[] fields = {
            "Donor name:", donor,
            "Item:", item,
            "Quantity:", quantity
        };

        int result = JOptionPane.showConfirmDialog(
            frame, fields, "Add Donation",
            JOptionPane.OK_CANCEL_OPTION
        );

        if (result == JOptionPane.OK_OPTION) {

            try {
                validateText(donor.getText(), item.getText());

                int amount = Integer.parseInt(
                    quantity.getText().trim()
                );

                Donation donation = new Donation(
                    nextDonationId(),
                    donor.getText().trim(),
                    item.getText().trim(),
                    amount
                );

                manager.addDonation(donation);
                showPage("Donations");

            } catch (NumberFormatException ex) {
                showMessage("Quantity must be a valid number.");
            } catch (IllegalArgumentException ex) {
                showMessage(ex.getMessage());
            }
        }
    }

    // ---------- HELPER METHODS ----------

    private static int nextUserId() {
        return manager.getUsers().size() + 1;
    }

    private static int nextRequestId() {
        return 101 + manager.getRequests().size();
    }

    private static int nextDonationId() {
        return 201 + manager.getDonations().size();
    }

    private static void validateText(String... values) {

        for (String value : values) {
            if (value == null || value.trim().isEmpty()) {
                throw new IllegalArgumentException(
                    "Please fill in all fields."
                );
            }
        }
    }

    private static void showMessage(String message) {
        JOptionPane.showMessageDialog(frame, message);
    }

    // ---------- DESIGN HELPERS ----------

    private static JPanel createPageLayout(
            String title, String subtitle) {

        JPanel page = new JPanel(new BorderLayout(0, 25));
        page.setOpaque(false);

        page.add(
            createHeader(title, subtitle),
            BorderLayout.NORTH
        );

        return page;
    }

    private static DefaultTableModel createTableModel(
            String[] columns) {

        return new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
    }

    private static JTable createTable(DefaultTableModel model) {

        JTable table = new JTable(model);

        table.setRowHeight(42);
        table.setFont(new Font("SansSerif", Font.PLAIN, 14));
        table.setForeground(TEXT);
        table.setBackground(Color.WHITE);
        table.setGridColor(new Color(225, 230, 237));
        table.setSelectionBackground(new Color(220, 235, 250));
        table.setSelectionForeground(TEXT);

        table.getTableHeader().setFont(
            new Font("SansSerif", Font.BOLD, 14)
        );

        table.getTableHeader().setBackground(
            new Color(235, 240, 246)
        );

        table.getTableHeader().setForeground(TEXT);
        table.setFillsViewportHeight(true);

        return table;
    }

    private static JPanel createTablePanel(
            String title, JTable table) {

        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(Color.WHITE);
        panel.setBorder(
            BorderFactory.createTitledBorder(title)
        );

        panel.add(
            new JScrollPane(table),
            BorderLayout.CENTER
        );

        return panel;
    }

    private static JButton createButton(
            String text, Color color) {

        JButton button = new JButton(text);

        button.setBackground(color);
        button.setForeground(Color.WHITE);
        button.setFont(new Font("SansSerif", Font.BOLD, 13));
        button.setFocusPainted(false);
        button.setBorder(
            new EmptyBorder(11, 16, 11, 16)
        );
        button.setCursor(new Cursor(Cursor.HAND_CURSOR));

        return button;
    }

    public static JPanel createCard(
            String title, String number, Color color) {

        JPanel card = new JPanel();

        card.setLayout(
            new BoxLayout(card, BoxLayout.Y_AXIS)
        );

        card.setBackground(Color.WHITE);
        card.setBorder(
            new EmptyBorder(22, 22, 22, 22)
        );

        JLabel titleLabel = new JLabel(title);
        titleLabel.setFont(
            new Font("SansSerif", Font.PLAIN, 15)
        );
        titleLabel.setForeground(TEXT);

        JLabel numberLabel = new JLabel(number);
        numberLabel.setFont(
            new Font("SansSerif", Font.BOLD, 34)
        );
        numberLabel.setForeground(color);

        card.add(titleLabel);
        card.add(Box.createVerticalStrut(16));
        card.add(numberLabel);

        return card;
    }
}
