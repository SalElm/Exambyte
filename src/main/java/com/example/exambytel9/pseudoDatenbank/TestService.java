package com.example.exambytel9.pseudoDatenbank;

import com.example.exambytel9.geschaeftslogik.WochenTest;
import com.example.exambytel9.pseudoDatenbank.InMemoryTestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class TestService {

    private final InMemoryTestRepository testRepository;

    @Autowired
    public TestService(InMemoryTestRepository testRepository) {
        this.testRepository = testRepository;
    }

    public WochenTest saveTest(WochenTest test) {

        return testRepository.save(test);
    }

    public WochenTest findById(Integer id) {
        Optional<WochenTest> optionalTest = testRepository.findById(id);
        return optionalTest.orElse(null);
    }

    public void deleteTest(Integer id) {
        testRepository.deleteById(id);
    }

    public ArrayList<WochenTest> getTests() {
        System.out.println("Lade alle Tests: " + testRepository.findAll().size());  // Anzahl der Tests ausgeben
        return testRepository.findAll();
    }
}