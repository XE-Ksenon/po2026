package agh.po.symulator;

public class Samochod {
    public Silnik silnik;
    public SkrzyniaBiegow skrzyniaBiegow;
    public Pozycja pozycja = new Pozycja(0, 0);
    String model;
    String numerRejestracyjny;
    int waga;

    public Samochod(String model, String numerRejestracyjny, int waga, Silnik silnik, SkrzyniaBiegow skrzyniaBiegow) {
        this.model = model;
        this.numerRejestracyjny = numerRejestracyjny;
        this.waga = waga;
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

    public String getModel() {
        return model;
    }

    public String getNumerRejestracyjny() {
        return numerRejestracyjny;
    }

    public int getWaga() {
        return waga;
    }

    public double getAktualnaPredkosc(){
        double predkosc;

        if(skrzyniaBiegow.aktualnyBieg != 0)
        {
            predkosc = 2.02 * silnik.obroty / skrzyniaBiegow.przelozenia.get(skrzyniaBiegow.aktualnyBieg + 1) / 60.0;
        }
        else{
            predkosc = 0;
        }
        return predkosc;
    }

    public String toString()
    {
        return model;
    }
}
