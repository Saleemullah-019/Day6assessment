package com.example.models;

public class Bug extends Issue {

    private String severity;
    private String status;

    public Bug(int id, String title, String assignedTo, String severity, String status) {
        super(id, title, assignedTo);
        this.severity = severity;
        this.status = status;
    }

    public String getSeverity() {
        return severity;
    }

    public String getStatus() {
        return status;
    }

    @Override
    public String getType() {
        return "Bug";
    }

    @Override
    public void displayDetails() {
        System.out.println("Bug ID: " + getId());
        System.out.println("Title: " + getTitle());
        System.out.println("Assigned To: " + getAssignedTo());
        System.out.println("Severity: " + severity);
        System.out.println("Status: " + status);
        System.out.println("----------------------");
    }
}