package Oops_Concept;
import java.util.*;
public class abstract04 {
    abstract static class Animal{
        void eat(){
            System.out.println("Animal Eat");
        }
        abstract void walk();
    }
    static class Horse extends Animal{
        void walk(){
            System.out.println("Walks on four legs");
        }
    }
    static class chicken extends Animal{
        void walk(){
            System.out.println("Walks on two legs");
        }
    }
    static void main(String[] args) {
        Horse h = new Horse();
        h.walk();
        h.eat();
        chicken c = new chicken();
        c.walk();
        c.eat();
    }
}
