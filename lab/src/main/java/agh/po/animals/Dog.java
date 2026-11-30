package agh.po.animals;


public class Dog extends Animal {
    public Dog() {
        legs = 4;
        name = "Dog";
    }

    @Override
    public void makeSound() {
        System.out.println("Hau hau!");
    }

    public String getDescryption() {
        return "";
    }

}
