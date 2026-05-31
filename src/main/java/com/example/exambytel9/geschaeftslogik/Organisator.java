package com.example.exambytel9.geschaeftslogik;

import java.util.ArrayList;
import java.util.List;

public class Organisator extends User {
    private List<Long> createdTests;

    // Konstruktor
    public Organisator(Long id, String username, String email, String password) {
        super(id, username, email, password);
        this.createdTests = new ArrayList<>();
    }

    // Getter und Setter
    public List<Long> getCreatedTests() {
        return createdTests;
    }

    public void setCreatedTests(List<Long> createdTests) {
        this.createdTests = createdTests;
    }

    // Methoden
    public void createTest(Long testId) {
        if (!createdTests.contains(testId)) {
            createdTests.add(testId);
        }
    }

    public void removeTest(Long testId) {
        createdTests.remove(testId);
    }

    @Override
    public String getRole() {
        return "Organisator";
    }
}
