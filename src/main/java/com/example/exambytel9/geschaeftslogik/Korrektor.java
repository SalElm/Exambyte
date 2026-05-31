package com.example.exambytel9.geschaeftslogik;

import java.util.HashMap;
import java.util.Map;

public class Korrektor extends User {
    private Map<Long, Boolean> gradedTests;

    // Konstruktor
    public Korrektor(Long id, String username, String email, String password) {
        super(id, username, email, password);
        this.gradedTests = new HashMap<>();
    }

    // Getter und Setter
    public Map<Long, Boolean> getGradedTests() {
        return gradedTests;
    }

    public void setGradedTests(Map<Long, Boolean> gradedTests) {
        this.gradedTests = gradedTests;
    }

    // Methoden
    public void gradeTest(Long testId, boolean isCompleted) {
        gradedTests.put(testId, isCompleted);
    }

    public boolean hasGradedTest(Long testId) {
        return gradedTests.containsKey(testId) && gradedTests.get(testId);
    }

    @Override
    public String getRole() {
        return "Korrektor";
    }
}
