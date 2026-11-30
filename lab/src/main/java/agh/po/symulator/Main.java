package agh.po.symulator;

public class Main {
    public static void main(String[] args){
        Samochod samochod =new Samochod();

        samochod.wlacz();
        samochod.sprzeglo.wcisnij();
        samochod.skrzyniaBiegow.ZwiekszBieg();
        samochod.skrzyniaBiegow.ZwiekszBieg();
        samochod.sprzeglo.zwolnij();
        samochod.pozycja.aktualizujPozycje(10, 5);

        System.out.println("Obroty: " + samochod.silnik.getObroty()
                + ", bieg: " + samochod.skrzyniaBiegow.getAktBieg()
                + ", sprzeglo: " + samochod.sprzeglo.getStanSprzegla()
                + ", " + samochod.pozycja.getpozycja());

        samochod.skrzyniaBiegow.ZmniejszBieg();
        samochod.wylacz();

        System.out.println("Po wylaczeniu - obroty: " + samochod.silnik.getObroty()
                + ", bieg: " + samochod.skrzyniaBiegow.getAktBieg());
    }
}
