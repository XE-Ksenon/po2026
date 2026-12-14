package agh.po.symulator;

import java.util.List;

public class Sprzeglo extends Komponent{

    boolean stanSpzregla = false;

    public Sprzeglo() {
    }

    public Sprzeglo(String nazwa, int waga, int cena) {
        super(nazwa, waga, cena);
    }

    public boolean getStanSpzregla() {
        return stanSpzregla;
    }

    public void zwolnij(){
        stanSpzregla = false;
    }

    public void wcisnij(){
        stanSpzregla = true;
    }
}
