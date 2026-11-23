package agh.po.symulator;

public class Sprzeglo extends Komponent{
    boolean stanSpzregla = false;

    public void wcisnij(){
        stanSpzregla = true;
    }

    public Sprzeglo() {
    }

    public Sprzeglo(String nazwa, int waga, int cena) {
        super(nazwa, waga, cena);
    }

    public void zwolnij(){
        stanSpzregla = false;
    }
}
