package com.example;

import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

import com.example.dao.BugDAO;
import com.example.exceptions.EmptyTitleException;
import com.example.exceptions.InvalidSeverityException;
import com.example.models.Bug;
import com.example.models.Task;
import com.example.services.IssueService;

public class App {

    public static void logError(String message) {

        try {

            FileWriter fw = new FileWriter("error.log", true);

            fw.write(message + "\n");

            fw.close();

        } catch (IOException e) {

            System.out.println("Error writing log file");
        }
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        IssueService service = new IssueService();

        BugDAO dao = new BugDAO();

        while (true) {

            System.out.println("\n===== Bug Tracker Menu =====");

            System.out.println("1. Add Bug");
            System.out.println("2. Add Task");
            System.out.println("3. View All Issues");
            System.out.println("4. Update Bug Status");
            System.out.println("5. Delete Bug");
            System.out.println("6. Exit");

            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Bug ID: ");
                        int bugId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String title = sc.nextLine();

                        System.out.print("Enter Assigned To: ");
                        String assignedTo = sc.nextLine();

                        System.out.print("Enter Severity (Low/Medium/High): ");
                        String severity = sc.nextLine();

                        System.out.print("Enter Status: ");
                        String status = sc.nextLine();

                        Bug bug = new Bug(
                                bugId,
                                title,
                                assignedTo,
                                severity,
                                status
                        );

                        service.addIssue(bug);

                        dao.insertBug(bug);

                        break;

                    case 2:

                        System.out.print("Enter Task ID: ");
                        int taskId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter Title: ");
                        String taskTitle = sc.nextLine();

                        System.out.print("Enter Assigned To: ");
                        String taskAssigned = sc.nextLine();

                        System.out.print("Enter Estimated Hours: ");
                        int hours = sc.nextInt();

                        Task task = new Task(
                                taskId,
                                taskTitle,
                                taskAssigned,
                                hours
                        );

                        service.addIssue(task);

                        break;

                    case 3:

                        service.displayAllIssues();

                        dao.getAllBugs();

                        break;

                    case 4:

                        System.out.print("Enter Bug ID: ");
                        int updateId = sc.nextInt();
                        sc.nextLine();

                        System.out.print("Enter New Status: ");
                        String newStatus = sc.nextLine();

                        dao.updateStatus(updateId, newStatus);

                        break;

                    case 5:

                        System.out.print("Enter Bug ID to delete: ");
                        int deleteId = sc.nextInt();

                        dao.deleteBug(deleteId);

                        break;

                    case 6:

                        System.out.println("Exiting Application...");
                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");
                }

            } catch (InvalidSeverityException | EmptyTitleException e) {

                System.out.println("Custom Exception: " + e.getMessage());

                logError(e.getMessage());

            } catch (Exception e) {

                System.out.println("Error: " + e.getMessage());

                logError(e.getMessage());
            }
        }
    }
}