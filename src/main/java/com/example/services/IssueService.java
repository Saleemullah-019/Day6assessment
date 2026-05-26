package com.example.services;

import java.util.ArrayList;
import java.util.List;

import com.example.exceptions.EmptyTitleException;
import com.example.exceptions.InvalidSeverityException;
import com.example.models.Bug;
import com.example.models.Issue;

public class IssueService {

    private List<Issue> issues = new ArrayList<>();

    public void addIssue(Issue issue)
            throws InvalidSeverityException, EmptyTitleException {

        if (issue.getTitle() == null || issue.getTitle().trim().isEmpty()) {

            throw new EmptyTitleException("Title cannot be empty");
        }

        if (issue instanceof Bug) {

            Bug bug = (Bug) issue;

            String severity = bug.getSeverity();

            if (!(severity.equalsIgnoreCase("Low")
                    || severity.equalsIgnoreCase("Medium")
                    || severity.equalsIgnoreCase("High"))) {

                throw new InvalidSeverityException(
                        "Severity must be Low, Medium, or High");
            }
        }

        issues.add(issue);

        System.out.println("Issue added successfully!");
    }

    public void displayAllIssues() {

        if (issues.isEmpty()) {

            System.out.println("No issues found.");
            return;
        }

        for (Issue issue : issues) {

            issue.displayDetails();
        }
    }

    public List<Issue> getIssuesByType(String type) {

        List<Issue> filtered = new ArrayList<>();

        for (Issue issue : issues) {

            if (issue.getType().equalsIgnoreCase(type)) {

                filtered.add(issue);
            }
        }

        return filtered;
    }
}