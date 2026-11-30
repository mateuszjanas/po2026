package agh.po.animals;


public class Snake extends Animal {
    public Snake() {
        legs = 0;
        name = "Snake";
    }
    @Override
    public void makeSound() {
        System.out.println("Sss...");
    }


    public String getDescryption() {
        return "";
    }

}