package com.example.exambytel9.WebUI;
import com.example.exambytel9.config.AppUserService;
import com.example.exambytel9.geschaeftslogik.TestFile;
import com.example.exambytel9.geschaeftslogik.WochenTest;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

//StudentController
@Controller
@RequestMapping(path = "/Student")
public class StudentController {

    private final TestFile testFile;
    private final Map<Integer, Map<String, String>> testAntworten = new HashMap<>(); //TEMP
    public StudentController() {
        this.testFile = new TestFile(); // Testdatenbank
    }

    @GetMapping
    @Secured("ROLE_STUDENT")
    public String getStudentlanding(Authentication authentication, Model model) {
        OAuth2User oauth2User = (OAuth2User) authentication.getPrincipal();  // Das ist eig useless ist nur damit Hallo, {name} auch was stehen hat
        String username = oauth2User.getAttribute("login");  // aber das wird ja später eh die Namen vom Login nehmen also placeholder
        model.addAttribute("name", username);  // das kann später alles weg
        return "Student/studentlanding";


    }

    @GetMapping("/AlleTests")
    public String getAlleTests(Model model) {
        List<WochenTest> tests = testFile.getTestDatenbank();
        model.addAttribute("tests", tests); // dadurch kann man in die in thymeleaf benutzen

        return "Student/AlleTests";
    }
    @GetMapping("/test/{id}")
    public String getTestBearbeiten(@PathVariable int id, Model model) {
        WochenTest test = testFile.getTestById(id); // Methode zum Laden des Tests anhand der ID
        model.addAttribute("test", test);
        return "Student/TestBearbeiten"; //
    }
    @PostMapping("/test/{id}/submit")
    public String getTestSubmit(@PathVariable int id, @RequestParam Map<String, String> antworten) {
        testAntworten.put(id, new HashMap<>(antworten)); // brauchen DB, logik wie man sein bearbeitetes Blatt abschickt
        return "Student/submitted";
    }

    public Map<String, String> getTestAntworten(int testId) {
        return testAntworten.getOrDefault(testId, new HashMap<>()); // Mit gpt keine ahjnung wie man hashmaps benutzt oder warum
        // das ist nur temp bis wir eine Datenbank haben an die man submitten kann
    }
}
