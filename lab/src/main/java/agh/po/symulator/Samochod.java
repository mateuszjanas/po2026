package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzyniaBiegow;
    Sprzeglo sprzeglo;
    Pozycja pozycja;

    public Samochod(){
        this.silnik = new Silnik("Mercedes", "OM601");
        this.skrzyniaBiegow = new SkrzyniaBiegow("Mercedes", "4-biegowa");
        this.sprzeglo = new Sprzeglo("Sachs", "Standard");
        this.pozycja = new Pozycja(0, 0);
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzyniaBiegow, Sprzeglo sprzeglo, Pozycja pozycja){
        this.silnik = silnik;
        this.skrzyniaBiegow = skrzyniaBiegow;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
    }

    void wlacz(){
        silnik.uruchom();
    }
    void wylacz(){
        silnik.zatrzymaj();
        int x=skrzyniaBiegow.getAktBieg();
        for(int i=0;i<x;i++){
            skrzyniaBiegow.ZmniejszBieg();
        }
        if(x==-1){
            skrzyniaBiegow.ZwiekszBieg();
        }
    }
}
