package com.example.exambytel9.WebUI;


import com.example.exambytel9.geschaeftslogik.Aufgabe;
import com.example.exambytel9.geschaeftslogik.Freitext;
import com.example.exambytel9.geschaeftslogik.MultipleChoice;
import com.example.exambytel9.geschaeftslogik.WochenTest;
import com.example.exambytel9.pseudoDatenbank.TestService;
import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.support.SessionStatus;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.ArrayList;


@Controller
@RequestMapping(path = "/Organisator")
public class OrganisatorControllerSeite {



    private TestService testService;

    public OrganisatorControllerSeite(TestService service) {
        this.testService = service;
    }

    @ModelAttribute("test")
    public WochenTest getDefaultTest() {
        return new WochenTest(); // Stellt sicher, dass immer ein Objekt vorhanden ist
    }

    @GetMapping
    @Secured("ROLE_ORGANISATOR")
    public String getorganisatormain() {

        return "Organisator/organisatormain";
    }

    @GetMapping("/CreateTest")
    @Secured("ROLE_ORGANISATOR")
    public String getCreateTest() {

        return "Organisator/CreateTest";
    }

    @PostMapping("/CreateTest")
    @Secured("ROLE_ORGANISATOR")
    public String processTestForm(@ModelAttribute("test") WochenTest test //enthalt automatisch namen usw.
    ) {
        testService.saveTest(test);
        return "redirect:/Organisator";
    }


    @GetMapping("/Aufgabenliste")
    @Secured("ROLE_ORGANISATOR")
    public String getaufgabenliste(Model model) {

        ArrayList<WochenTest> tests = testService.getTests();
        model.addAttribute("tests", tests);
        return "Organisator/AufgabenlisteOrga";

    }

    //testid als Pfadparameter eingelesen über href mit thymeleaf eingefügt
    @GetMapping("/AufgabenlisteOrga/{testid}")
    @Secured("ROLE_ORGANISATOR")
    //Pathvariable rausgelesen um sie zum identifizieren des tests zu benutzen
    public String gettestvorschau(Model model, @PathVariable("testid") int testid) {
        //Laden von Test und Aufgaben durch Identifizierung von testservice
        WochenTest test = testService.findById(testid);
        ArrayList<Aufgabe> aufgaben = test.getAufgaben();

        model.addAttribute("aufgaben", aufgaben);
        model.addAttribute("wochenTest", test);

        return "Organisator/testVorschau";
    }


    @GetMapping("/Aufgabenliste/Mc")
    @Secured("ROLE_ORGANISATOR")
    public String getAddTaskMc(@RequestParam("testId") int testId, Model model) {
        // Den Test anhand der ID aus der Service-Liste holen
        WochenTest test = testService.getTests().stream()
                .filter(t -> t.getId() == testId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Test nicht gefunden"));

        // Eine neue MultipleChoice-Aufgabe erstellen und dem Modell hinzufügen

        MultipleChoice neueAufgabe = new MultipleChoice();

        neueAufgabe.setTestArt(true) ;


        model.addAttribute("neueAufgabe", neueAufgabe);
        model.addAttribute("test", test); // Den Test für die spätere Verarbeitung speichern

        return "Organisator/addTaskMc"; // Zurück zum Formular
    }

    @PostMapping("/Aufgabenliste/Mc")
    @Secured("ROLE_ORGANISATOR")
    public String addTaskMc(
            @ModelAttribute("neueAufgabe") MultipleChoice aufgabe,
            @RequestParam("testId") int testId) {

        // Den Test anhand der ID aus der Service-Liste holen
        WochenTest test = testService.getTests().stream()
                .filter(t -> t.getId() == testId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Test nicht gefunden"));

        // Die Aufgabe dem Test hinzufügen
        aufgabe.setTestArt(true);
        test.getAufgaben().add(aufgabe);

        return "redirect:/Organisator/Aufgabenliste"; // Zurück zur Aufgabenliste
    } 

    @GetMapping("/Aufgabenliste/Text")
    @Secured("ROLE_ORGANISATOR")
    public String getAddTaskText(@RequestParam("testId") int testId, Model model) {
        // Den Test anhand der ID aus der Service-Liste holen
        WochenTest test = testService.getTests().stream()
                .filter(t -> t.getId() == testId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Test nicht gefunden"));

        // Eine neue MultipleChoice-Aufgabe erstellen und dem Modell hinzufügen

        Freitext neueAufgabe = new Freitext();
        neueAufgabe.setTestArt(false);
        model.addAttribute("neueAufgabe", neueAufgabe);
        model.addAttribute("test", test); // Den Test für die spätere Verarbeitung speichern

        return "Organisator/addTaskText"; // Zurück zum Formular
    }

    @PostMapping("/Aufgabenliste/Text")
    @Secured("ROLE_ORGANISATOR")
    public String addTaskMcText(
            @ModelAttribute("neueAufgabe") Freitext aufgabe,
            @RequestParam("testId") int testId) {

        // Den Test anhand der ID aus der Service-Liste holen
        WochenTest test = testService.getTests().stream()
                .filter(t -> t.getId() == testId)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Test nicht gefunden"));
        aufgabe.setTestArt(false);
        // Die Aufgabe dem Test hinzufügen
        test.getAufgaben().add(aufgabe);

        return "redirect:/Organisator/Aufgabenliste"; // Zurück zur Aufgabenliste
    }







    @GetMapping("/Ergebnisstandseite")
    @Secured("ROLE_ORGANISATOR")
    public String getergebnisstandseite() {
        return "Organisator/Ergebnisstandseite";
    }

    @GetMapping("Korrekturstandseite")
    @Secured("ROLE_ORGANISATOR")
    public String getkorrekturstandseite() {
        return "Organisator/Korrekturstandseite";
    }

    @GetMapping("/Freitextantworten")
    @Secured("ROLE_ORGANISATOR")
    public String getFreitextantwortenseite() {
        return "Organisator/Freitextantwortenseite";
    }

}
