package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzyniaBiegow;
    Sprzeglo sprzeglo;
    Pozycja pozycja;
    private static double A= 0.005;
    public Samochod(){
        this.silnik = new Silnik("Mercedes", "OM601");
        this.skrzyniaBiegow = new SkrzyniaBiegow("Mercedes", "4-biegowa",this.sprzeglo);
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
        sprzeglo.wcisnij();
        int x=skrzyniaBiegow.getAktBieg();
        for(int i=0;i<x;i++){
            skrzyniaBiegow.ZmniejszBieg();
        }
        if(x==-1){
            skrzyniaBiegow.ZwiekszBieg();
        }
        sprzeglo.zwolnij();
    }
    public double getAktPredkosc(){
        return  A*silnik.getObroty()*skrzyniaBiegow.getAktPrzelozenie();
    }
    public void jedzDo(Pozycja cel){
        double dt=0.1;
        while (pozycja.getX()!=cel.getX() || pozycja.getY()!=cel.getY()) {
            double V =getAktPredkosc();
            if(V<=0){
                System.out.println("Samochod stoi w miejscu (V=0)");
                break;
            }
            pozycja.przemiesc(dt,V,cel);
        }

    }
}
