package agh.po.symulator;

public class Main {
    public static void main(String args[]){
        Samochod samochod = new Samochod(new Silnik("1.8 V-TEC", 200, 12000, 9500), new SkrzyniaBiegow(6));

        samochod.wlacz();

        samochod.skrzyniaBiegow.zwiekszBieg();
        samochod.wypiszStanSamochodu();
        samochod.skrzyniaBiegow.zwiekszBieg();
        samochod.wypiszStanSamochodu();
        samochod.skrzyniaBiegow.zwiekszBieg();
        samochod.wypiszStanSamochodu();

        samochod.skrzyniaBiegow.zmniejszBieg();
        samochod.wypiszStanSamochodu();

        samochod.skrzyniaBiegow.zwiekszBieg();
        samochod.wypiszStanSamochodu();
        samochod.skrzyniaBiegow.zwiekszBieg();
        samochod.wypiszStanSamochodu();

        samochod.skrzyniaBiegow.zmniejszBieg();
        samochod.wypiszStanSamochodu();

        samochod.skrzyniaBiegow.zwiekszBieg();
        samochod.wypiszStanSamochodu();

        samochod.wylacz();


    }
}
