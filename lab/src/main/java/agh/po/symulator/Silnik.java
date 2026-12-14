package agh.po.symulator;

public class Silnik extends Komponent{
    int maxObroty;
    int obroty = 0;

    public Silnik(int maxObroty) {
        this.maxObroty = maxObroty;
    }

    public Silnik(String nazwa, int waga, int cena, int maxObroty) {
        super(nazwa, waga, cena);
        this.maxObroty = maxObroty;
    }

    public int getObroty() {
        return obroty;
    }

    public void zwiekszObroty(){
        obroty += 500;
    }

    public void zmnijeszObroty(){
        obroty -= 500;
    }

    public void uruchom(){
        obroty = 1000;
    }

    public void zatrzymaj(){
        obroty = 0;
    }
}
