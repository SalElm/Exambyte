package com.example.exambytel9.geschaeftslogik;

import java.util.ArrayList;
import java.util.List;

public class Student extends User {
    private List<Long> enrolledTests;
    private int completedTests;

    // Konstruktor
    public Student(Long id, String username, String email, String password) {
        super(id, username, email, password);
        this.enrolledTests = new ArrayList<>();
        this.completedTests = 0;
    }

    // Getter und Setter
    public List<Long> getEnrolledTests() {
        return enrolledTests;
    }

    public void setEnrolledTests(List<Long> enrolledTests) {
        this.enrolledTests = enrolledTests;
    }

    public int getCompletedTests() {
        return completedTests;
    }

    public void setCompletedTests(int completedTests) {
        this.completedTests = completedTests;
    }

    // Methoden
    public void enrollInTest(Long testId) {
        if (!enrolledTests.contains(testId)) {
            enrolledTests.add(testId);
        }
    }

    public void completeTest() {
        this.completedTests++;
    }

    @Override
    public String getRole() {
        return "Student";
    }
}