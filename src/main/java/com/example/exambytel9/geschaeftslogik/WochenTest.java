package com.example.exambytel9.geschaeftslogik;

import java.time.LocalDateTime;
import java.util.ArrayList;

public class WochenTest /*implements WochenTestInterface*/{
    private double minBestanden;
    public String getTestName() {
        return testName;
    }

    public void setTestName(String testName) {
        this.testName = testName;
    }

    public LocalDateTime getStartZeit() {
        return startZeit;
    }

    public void setStartZeit(LocalDateTime startZeit) {
        this.startZeit = startZeit;
    }

    public LocalDateTime getEndZeit() {
        return endZeit;
    }

    public void setEndZeit(LocalDateTime endZeit) {
        this.endZeit = endZeit;
    }

    public LocalDateTime getVeroeffentlichung() {
        return veroeffentlichung;
    }

    public void setVeroeffentlichung(LocalDateTime veroeffentlichung) {
        this.veroeffentlichung = veroeffentlichung;
    }


    public ArrayList<Aufgabe> getAufgaben() {
        return aufgaben;
    }

    public void setAufgaben(ArrayList<Aufgabe> aufgaben) {
        this.aufgaben = aufgaben;
    }

    public double getMaxPunkteTest() {
        maxPunkteTest = 0;
        for (Aufgabe aufgabe : this.aufgaben) {
            maxPunkteTest += aufgabe.getMaxPunkte();
        }
        return maxPunkteTest;
    }

    public void setMaxPunkteTest(int maxPunkteTest) {
        this.maxPunkteTest = maxPunkteTest;
    }

    public Integer getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String testName;
    public int id;
    public LocalDateTime startZeit;
    public LocalDateTime endZeit;
    public LocalDateTime veroeffentlichung;
    public ArrayList<Aufgabe> aufgaben;
    public double maxPunkteTest;


    public WochenTest(String TestName, LocalDateTime StartZeit,
                      LocalDateTime EndZeit, LocalDateTime Veroeffentlichung, ArrayList<Aufgabe> Aufgaben, int id)
    {
        this.testName = TestName;
        this.startZeit = StartZeit;
        this.endZeit = EndZeit;
        this.veroeffentlichung = Veroeffentlichung;
        this.aufgaben = Aufgaben;


        this.id = id;
    }

    public WochenTest() {
        this.aufgaben = new ArrayList<>();

    }

    public void addAufgabe(Aufgabe frage) {
        if (this.aufgaben == null) {
            this.aufgaben = new ArrayList<>();
        }
        this.aufgaben.add(frage);

        // Oder, wenn Du immer eine neue leere Aufgabe mit einer Standardimplementierung hinzufügen möchtest:
    /*
    Aufgabe neueAufgabe = new Aufgabe() {
        @Override
        public double berechnePunkte(Object antwort) {
            return 0;
        }
    };
    this.Aufgaben.add(neueAufgabe);
    */
    }

 /*   LocalDateTime Heute = LocalDateTime.now();
    DateTimeFormatter normalFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    String formattedDate = Heute.format(HeFormat);
*/
 public double berechneGesamtPunkte() {
     double gesamtPunkte = 0;
     for (Aufgabe aufgabe : aufgaben) {
         gesamtPunkte += aufgabe.berechnePunkte(null); // Für MultipleChoice die automatisch korrigiert werden
         if (aufgabe instanceof Freitext) {
             gesamtPunkte += ((Freitext) aufgabe).getVergebenePunkte(); // Für Freitext wo die Punkte manuell vergeben werden
         }
     }
     return gesamtPunkte;
 }
    public boolean istBeendet() {
        boolean beendet = false;

        if(LocalDateTime.now().isAfter(endZeit)){ //Wenn Zeit abläuft dann aufgabe schließen
            beendet = true;
        }

        return beendet;


    }
    public double getMinBestanden() {
        return minBestanden;
    }

    public void setMinBestanden(double minBestanden) {
        this.minBestanden = minBestanden;
    }
    public boolean istBestanden() {
        double erreichtePunkte = berechneGesamtPunkte();
        double bestandenePunkte = getMaxPunkteTest() * (minBestanden / 100); // weil minbestanden in prozent ist
        return erreichtePunkte >= bestandenePunkte; // gucken ob man bestanden hat
    }


    public boolean istBearbeitung() {
        boolean inBearbeitung = false;

        return inBearbeitung;

    }

}
