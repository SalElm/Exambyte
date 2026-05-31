package com.example.exambytel9.WebUI;

import org.springframework.security.access.annotation.Secured;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@Controller
public class ControllerT1 {

//Auf den Get-Befehl("/") wird die Standardseite aufgerufen und folgender Html-String zurückgegeben
    @GetMapping("/")
    public String index(){
        return "main";
    }

    //Auf den Get-Befehl("/hello") wird die hello Seite aufgerufen und folgender Html-String zurückgegeben1

    //@Secured("ROLE_ORGANISATION")
    //@RequestMapping(path = "/hello", method = RequestMethod.GET)
    @GetMapping("/hello")
    public @ResponseBody String Test1() {
        return "<h1> Hello Guys </h1>";
    }

}
