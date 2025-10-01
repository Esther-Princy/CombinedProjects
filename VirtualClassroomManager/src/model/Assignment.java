package model;

import java.util.HashSet;
import java.util.Set;

public class Assignment {
    private String details;
    private Set<String> submittedBy; // student IDs who submitted

    public Assignment(String details) {
        this.details = details;
        this.submittedBy = new HashSet<>();
    }

    public String getDetails() { return details; }

    public void markSubmitted(String studentId) {
        submittedBy.add(studentId);
    }

    public boolean isSubmittedBy(String studentId) {
        return submittedBy.contains(studentId);
    }
}
