package agh.po.symulator;

public class SkrzyniaBiegow extends Komponent{
    public SkrzyniaBiegow(String producent,String model,Sprzeglo sprzeglo) {
        super(producent, model);
        this.sprzeglo =sprzeglo;
    }
    private int aktualnyBieg;
    private int iloscBiegow=4;
    private Sprzeglo sprzeglo;
    public int getAktBieg(){
        return aktualnyBieg;
    }
    public double getAktPrzelozenie(){
        switch (aktualnyBieg){
            case -1: return 3.2;
            case 1: return 3.5;
            case 2: return 2.1;
            case 3: return 1.4;
            case 4: return 1.0;
            default: return 0.0;
        }
    }
    public void ZwiekszBieg() throws Exception{
        if(!sprzeglo.getStanSprzegla()){
            throw new Exception("Sprzegło nie jest wcisniete");
        }
        if (aktualnyBieg < iloscBiegow) {
            this.aktualnyBieg = aktualnyBieg + 1;
        }
    }
    public void ZmniejszBieg() throws Exception{
        if(!sprzeglo.getStanSprzegla()){
            throw new Exception("Sprzegło nie jest wcisniete");
        }
        if(aktualnyBieg>-1) {
            this.aktualnyBieg = aktualnyBieg - 1;
        }
    }

}
