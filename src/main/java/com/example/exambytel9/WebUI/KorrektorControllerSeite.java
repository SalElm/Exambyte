package com.example.exambytel9.WebUI;


import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.*;

@Controller //RestController alle HandlerMethode verhalten sich als hätten sie @Responsebody annotation
@RequestMapping(path = "/Korrektor")
public class KorrektorControllerSeite {
    //Klasse die sich um die weiterleitung kümmert, jenachdem was für eine Rolle man hat zugeordnet wird
    //Hier wenn man als Korrektor einloggt, soll man hier hin weitergeleitet werden, wo dann eine Html seite zurückgegeben wird
    //Diese HTMLseite soll dann das Interface des Korrektors darstellen


    //GetMethode die beim Aufruf der KorrektorSeite aufgerufen wird
    @GetMapping
    @Secured("ROLE_CORRECTOR")
    public String getkorrektormain() {
        return "korrektormain";
    }


    @GetMapping(path = "/Aufgaben")
    @Secured("ROLE_CORRECTOR")
    public  String getaufgabenListe() {
        return "AufgabenlisteKorrek";
    }
}
