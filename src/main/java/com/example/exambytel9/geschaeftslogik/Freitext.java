package com.example.exambytel9.geschaeftslogik;
import com.example.exambytel9.geschaeftslogik.Aufgabe;
public class Freitext extends Aufgabe {
    // Punkte werden manuell von Korrektor verteilt

    //private String erklaeurung;

    private Double vergebenePunkte = null; // Punkte werden vom Korrektor vergeben

    public Freitext(boolean testArt, int id, String titel, String beschreibung, Integer maxPunkte, String erklaeurung) {
        super(false, id, titel, beschreibung, maxPunkte,erklaeurung);
        //System.out.println(testArt);
        //this.erklaeurung = erklaeurung;
    }

    public Freitext() {
        super();
    }



    @Override
    public double berechnePunkte(Object punkte) {
        if (punkte instanceof Double) {
            double vergebenePunkte = (double) punkte;
            return Math.min(vergebenePunkte, getMaxPunkte()); // MaxPunkte darf nicht überschritten werden
        }
        return 0;
    }
    public void setVergebenePunkte(double punkte) {
        this.vergebenePunkte = punkte;
    }

    public double getVergebenePunkte() {
        return vergebenePunkte != null ? vergebenePunkte : 0;
    }



}
