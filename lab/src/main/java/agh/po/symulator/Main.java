package agh.po.symulator;

import java.util.List;

public class Main {
    public static void main(String args[]){
        Samochod samochod = new Samochod("Honda CIVIC", "K1 CIVIC", 1100, new Silnik("1.8 V-TEC", 200, 12000, 9500), new SkrzyniaBiegow(6, List.of(3.600, 0.0, 3.778, 2.063, 1.455, 1.107, 1.107, 0.725)));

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
