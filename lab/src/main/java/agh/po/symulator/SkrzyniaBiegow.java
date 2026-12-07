package agh.po.symulator;

import java.util.List;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg = 0;
    int iloscBiegow;
    Sprzeglo sprzeglo = new Sprzeglo();
    List<Double> przelozenia;

    public SkrzyniaBiegow(int iloscBiegow, List<Double> przelozenia) {
        this.iloscBiegow = iloscBiegow;
        this.przelozenia = przelozenia;
    }

    public SkrzyniaBiegow(String nazwa, int waga, int cena, int iloscBiegow, List<Double> przelozenia) {
        super(nazwa, waga, cena);
        this.iloscBiegow = iloscBiegow;
        this.przelozenia = przelozenia;
    }

    public int getAktualnyBieg(){
        return aktualnyBieg;
    }

    public void zwiekszBieg(){
        if(aktualnyBieg + 1 <= iloscBiegow && sprzeglo.stanSpzregla)
        {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg(){
        if(aktualnyBieg - 1 >= 0 && sprzeglo.stanSpzregla)
        {
            aktualnyBieg--;
        }
    }
}
