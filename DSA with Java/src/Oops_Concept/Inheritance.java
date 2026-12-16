package Oops_Concept;
class Animal{
    String color;
    void breathe(){
        System.out.println("Breathe");
    }
    void eat(){
        System.out.println("Eats");
    }
}
class Mammals extends Animal{
    int legs;
}
class Fish extends Mammals{
    int fins;
    void swim(){
        System.out.println("Swim in water.");
    }
}
public class Inheritance {
    static void main(String[] args) {
        Fish shark = new Fish();
        shark.eat();
        shark.breathe();
        Fish fishy = new Fish();
        fishy.breathe();
        fishy.eat();
        fishy.legs = 4;
        System.out.println(fishy.legs);

    }
}
