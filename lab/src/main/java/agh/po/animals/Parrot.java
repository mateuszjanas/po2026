package agh.po.animals;

public class Parrot extends Animal{
    public Parrot(){
        legs=2;
        name="Parrot";
    }
    @Override
    public void makeSound() {
        System.out.println("Kra kra!");
    }

    public String getDescryption() {
        return "";
    }

}