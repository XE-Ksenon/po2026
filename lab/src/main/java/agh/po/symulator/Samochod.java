package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzyniaBiegow;

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzyniaBiegow) {
        this.silnik = silnik;
        this.skrzyniaBiegow = skrzyniaBiegow;
    }

    public void wlacz(){
        silnik.uruchom();
    }

    public void wylacz(){
        skrzyniaBiegow.aktualnyBieg = 0;
        silnik.zatrzymaj();
    }

    public void wypiszStanSamochodu() {
        System.out.println(silnik.obroty);
        System.out.println(skrzyniaBiegow.aktualnyBieg);
        System.out.println(skrzyniaBiegow.sprzeglo.stanSpzregla);
    }

    public double getAktualnaPredkosc(){
        return 2.02 * silnik.obroty / skrzyniaBiegow.przelozenia.get(skrzyniaBiegow.aktualnyBieg + 1) / 60.0;
    }
}
