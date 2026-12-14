package agh.po.symulator;

public class Samochod {
    Silnik silnik;
    SkrzyniaBiegow skrzyniaBiegow;
    Sprzeglo sprzeglo;
    Pozycja pozycja;
    private static double A = 0.005;

    public Samochod() {
        this.silnik = new Silnik("Mercedes", "OM601");
        this.sprzeglo = new Sprzeglo("Sachs", "Standard");
        this.skrzyniaBiegow = new SkrzyniaBiegow("Mercedes", "4-biegowa", this.sprzeglo);
        this.pozycja = new Pozycja(0, 0);
    }

    public Samochod(Silnik silnik, SkrzyniaBiegow skrzyniaBiegow, Sprzeglo sprzeglo, Pozycja pozycja) {
        this.silnik = silnik;
        this.skrzyniaBiegow = skrzyniaBiegow;
        this.sprzeglo = sprzeglo;
        this.pozycja = pozycja;
    }

    public void wlacz() {
        silnik.uruchom();
    }

    public void wylacz() {
        silnik.zatrzymaj();
        sprzeglo.wcisnij();
        try {
            int x = skrzyniaBiegow.getAktBieg();
            for (int i = 0; i < x; i++) {
                skrzyniaBiegow.ZmniejszBieg();
            }
            if (x == -1) {
                skrzyniaBiegow.ZwiekszBieg();
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
        sprzeglo.zwolnij();
    }

    public double getAktPredkosc() {
        return A * silnik.getObroty() * skrzyniaBiegow.getAktPrzelozenie();
    }

    public void jedzDo(Pozycja cel) {
        double dt = 0.1;
        while (pozycja.getX() != cel.getX() || pozycja.getY() != cel.getY()) {
            double V = getAktPredkosc();
            if (V <= 0) {
                System.out.println("Samochod stoi w miejscu (V=0)");
                break;
            }
            pozycja.przemiesc(dt, V, cel);
            System.out.println(pozycja.getpozycja() + " | V=" + V);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                break;
            }
        }
    }

    public Silnik getSilnik() {
        return silnik;
    }

    public SkrzyniaBiegow getSkrzyniaBiegow() {
        return skrzyniaBiegow;
    }

    public Sprzeglo getSprzeglo() {
        return sprzeglo;
    }

    public Pozycja getPozycja() {
        return pozycja;
    }
}
