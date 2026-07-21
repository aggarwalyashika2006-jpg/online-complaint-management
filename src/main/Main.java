package main;

import model.Complaint;
import model.ComplaintCategory;
import model.ComplaintPriority;
import model.ComplaintStatus;
import model.User;
import service.ComplaintService;
import service.UserService;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    private static final UserService userService =
            new UserService();

    private static final ComplaintService complaintService =
            new ComplaintService();

    public static void main(String[] args) {

        while (true) {

            printMainMenu();

            int choice = readInt();

            switch (choice) {

                case 1:
                    registerUser();
                    break;

                case 2:
                    userLogin();
                    break;

                case 3:
                    adminLogin();
                    break;

                case 4:
                    System.out.println("\nThank you for using Online Complaint Management System.");
                    System.exit(0);
                    break;

                default:
                    System.out.println("\nInvalid choice.");
            }
        }
    }

    private static void printMainMenu() {

        System.out.println("\n====================================");
        System.out.println(" ONLINE COMPLAINT MANAGEMENT SYSTEM ");
        System.out.println("====================================");
        System.out.println("1. Register");
        System.out.println("2. User Login");
        System.out.println("3. Admin Login");
        System.out.println("4. Exit");
        System.out.print("Enter choice : ");
    }

    private static void registerUser() {

        System.out.println("\n------ User Registration ------");

        System.out.print("Name : ");
        String name = scanner.nextLine();

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        boolean success =
                userService.registerUser(
                        name,
                        email,
                        password
                );

        if (success) {

            System.out.println("\nRegistration Successful.");

        } else {

            System.out.println("\nRegistration Failed.");
        }
    }

    private static void userLogin() {

        System.out.println("\n------ User Login ------");

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        if (!userService.login(email, password)) {

            System.out.println("\nInvalid Credentials.");

            return;
        }

        User user = userService.getLoggedInUser();

        if (!user.getRole().equalsIgnoreCase("USER")) {

            System.out.println("\nPlease login from Admin Login.");

            userService.logout();

            return;
        }

        userDashboard();
    }

    private static void adminLogin() {

        System.out.println("\n------ Admin Login ------");

        System.out.print("Email : ");
        String email = scanner.nextLine();

        System.out.print("Password : ");
        String password = scanner.nextLine();

        if (!userService.login(email, password)) {

            System.out.println("\nInvalid Credentials.");

            return;
        }

        if (!userService.isAdmin()) {

            System.out.println("\nAccess Denied.");

            userService.logout();

            return;
        }

        adminDashboard();
    }

    private static void userDashboard() {

        while (true) {

            System.out.println("\n========== USER DASHBOARD ==========");
            System.out.println("1. Submit Complaint");
            System.out.println("2. View My Complaints");
            System.out.println("3. Track Complaint");
            System.out.println("4. Give Feedback & Close Complaint");
            System.out.println("5. Logout");

            System.out.print("Enter choice : ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    submitComplaint();
                    break;

                case 2:
                    viewMyComplaints();
                    break;

                case 3:
                    trackComplaint();
                    break;

                case 4:
                    giveFeedback();
                    break;

                case 5:
                    userService.logout();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
        private static void adminDashboard() {

        while (true) {

            System.out.println("\n========== ADMIN DASHBOARD ==========");
            System.out.println("1. View All Complaints");
            System.out.println("2. Search Complaint");
            System.out.println("3. Assign Complaint");
            System.out.println("4. Update Status");
            System.out.println("5. Update Priority");
            System.out.println("6. Add Resolution");
            System.out.println("7. Logout");

            System.out.print("Enter choice : ");

            int choice = readInt();

            switch (choice) {

                case 1:
                    complaintService.displayComplaints(
                            complaintService.getAllComplaints());
                    break;

                case 2:
                    trackComplaint();
                    break;

                case 3:
                    assignComplaint();
                    break;

                case 4:
                    updateComplaintStatus();
                    break;

                case 5:
                    updateComplaintPriority();
                    break;

                case 6:
                    addResolution();
                    break;

                case 7:
                    userService.logout();
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    private static void submitComplaint() {

        User user = userService.getLoggedInUser();

        System.out.println("\n------ Submit Complaint ------");

        System.out.print("Title : ");
        String title = scanner.nextLine();

        System.out.print("Description : ");
        String description = scanner.nextLine();

        ComplaintCategory[] categories =
                ComplaintCategory.values();

        System.out.println("\nCategories");

        for (int i = 0; i < categories.length; i++) {
            System.out.println((i + 1) + ". " + categories[i]);
        }

        System.out.print("Choose Category : ");

        int categoryChoice = readInt();

        ComplaintPriority[] priorities =
                ComplaintPriority.values();

        System.out.println("\nPriorities");

        for (int i = 0; i < priorities.length; i++) {
            System.out.println((i + 1) + ". " + priorities[i]);
        }

        System.out.print("Choose Priority : ");

        int priorityChoice = readInt();

        Complaint complaint =
                complaintService.submitComplaint(
                        user.getUserId(),
                        title,
                        description,
                        categories[categoryChoice - 1],
                        priorities[priorityChoice - 1]
                );

        if (complaint == null) {

            System.out.println("\nComplaint could not be submitted.");

            return;
        }

        System.out.println("\nComplaint Submitted Successfully.");

        System.out.println("Complaint ID : "
                + complaint.getComplaintId());
    }

    private static void viewMyComplaints() {

        User user = userService.getLoggedInUser();

        ArrayList<Complaint> complaints =
                complaintService.getComplaintsByUser(
                        user.getUserId());

        complaintService.displayComplaints(
                complaints);
    }

    private static void trackComplaint() {

        System.out.print("\nEnter Complaint ID : ");

        String complaintId = scanner.nextLine();

        complaintService.displayComplaint(
                complaintId);
    }
        private static void giveFeedback() {

        System.out.print("\nEnter Complaint ID : ");
        String complaintId = scanner.nextLine();

        System.out.print("Enter Feedback : ");
        String feedback = scanner.nextLine();

        boolean success =
                complaintService.closeComplaint(
                        complaintId,
                        feedback
                );

        if (success) {
            System.out.println("\nComplaint Closed Successfully.");
        } else {
            System.out.println("\nComplaint Not Found.");
        }
    }

    private static void assignComplaint() {

        System.out.print("\nComplaint ID : ");
        String complaintId = scanner.nextLine();

        System.out.print("Assign To : ");
        String assignedTo = scanner.nextLine();

        boolean success =
                complaintService.assignComplaint(
                        complaintId,
                        assignedTo
                );

        if (success) {
            System.out.println("\nComplaint Assigned.");
        } else {
            System.out.println("\nComplaint Not Found.");
        }
    }

    private static void updateComplaintStatus() {

        System.out.print("\nComplaint ID : ");
        String complaintId = scanner.nextLine();

        ComplaintStatus[] statuses =
                ComplaintStatus.values();

        System.out.println();

        for (int i = 0; i < statuses.length; i++) {
            System.out.println((i + 1) + ". " + statuses[i]);
        }

        System.out.print("Choose Status : ");

        int choice = readInt();

        if (choice < 1 || choice > statuses.length) {
            System.out.println("\nInvalid Status.");
            return;
        }

        boolean success =
                complaintService.updateStatus(
                        complaintId,
                        statuses[choice - 1]
                );

        if (success) {
            System.out.println("\nStatus Updated.");
        } else {
            System.out.println("\nComplaint Not Found.");
        }
    }

    private static void updateComplaintPriority() {

        System.out.print("\nComplaint ID : ");
        String complaintId = scanner.nextLine();

        ComplaintPriority[] priorities =
                ComplaintPriority.values();

        System.out.println();

        for (int i = 0; i < priorities.length; i++) {
            System.out.println((i + 1) + ". " + priorities[i]);
        }

        System.out.print("Choose Priority : ");

        int choice = readInt();

        if (choice < 1 || choice > priorities.length) {
            System.out.println("\nInvalid Priority.");
            return;
        }

        boolean success =
                complaintService.updatePriority(
                        complaintId,
                        priorities[choice - 1]
                );

        if (success) {
            System.out.println("\nPriority Updated.");
        } else {
            System.out.println("\nComplaint Not Found.");
        }
    }

    private static void addResolution() {

        System.out.print("\nComplaint ID : ");
        String complaintId = scanner.nextLine();

        System.out.print("Resolution : ");
        String resolution = scanner.nextLine();

        boolean success =
                complaintService.addResolution(
                        complaintId,
                        resolution
                );

        if (success) {
            System.out.println("\nResolution Added.");
        } else {
            System.out.println("\nComplaint Not Found.");
        }
    }

    private static int readInt() {

        while (true) {

            try {

                int value =
                        Integer.parseInt(
                                scanner.nextLine());

                return value;

            } catch (NumberFormatException e) {

                System.out.print("Enter a valid number : ");
            }
        }
    }
}