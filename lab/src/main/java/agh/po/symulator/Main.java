package agh.po.symulator;

public class Main {
    public static void main(String[] args) throws Exception {
        Samochod samochod = new Samochod();

        samochod.wlacz();
        samochod.sprzeglo.wcisnij();
        samochod.skrzyniaBiegow.ZwiekszBieg();
        samochod.skrzyniaBiegow.ZwiekszBieg();
        samochod.sprzeglo.zwolnij();

        samochod.silnik.zwiekszObroty(2250);
        Pozycja cel = new Pozycja(20, 15);
        samochod.jedzDo(cel);

        System.out.println("Obroty: " + samochod.silnik.getObroty()
                + ", bieg: " + samochod.skrzyniaBiegow.getAktBieg()
                + ", sprzeglo: " + samochod.sprzeglo.getStanSprzegla()
                + ", " + samochod.pozycja.getpozycja());

        try {
            samochod.skrzyniaBiegow.ZmniejszBieg();
        } catch (Exception e) {
            System.out.println("Wyjatek: " + e.getMessage());
        }

        samochod.wylacz();

        System.out.println("Po wylaczeniu - obroty: " + samochod.silnik.getObroty()
                + ", bieg: " + samochod.skrzyniaBiegow.getAktBieg());
    }
}
