package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    int aktualnyBieg = 0;
    int iloscBiegow;
    Sprzeglo sprzeglo = new Sprzeglo();

    public SkrzyniaBiegow(int iloscBiegow) {
        this.iloscBiegow = iloscBiegow;
    }

    public SkrzyniaBiegow(String nazwa, int waga, int cena, int iloscBiegow) {
        super(nazwa, waga, cena);
        this.iloscBiegow = iloscBiegow;
    }

    public int getAktualnyBieg(){
        return aktualnyBieg;
    }

    public void zwiekszBieg(){
        if(aktualnyBieg + 1 <= iloscBiegow)
        {
            aktualnyBieg++;
        }
    }

    public void zmniejszBieg(){
        if(aktualnyBieg - 1 >= 0)
        {
            aktualnyBieg--;
        }
    }
}
