package Oops_Concept;
class Calculator{
    int sum(int a , int b){
        return a+b;
    }
    double sum(double a, double b){
        return a+b;
    }
}

class Animals{
    void eat(){
        System.out.println("Eat Anything");
    }
}
class Deer extends Animals{
    void eat(){
        System.out.println("Eat grass only");
    }
}
public class polymorphism {
    static void main(String[] args) {
        Calculator clc = new Calculator();
        System.out.println(clc.sum(4,6));
        System.out.println(clc.sum(5.7, 789.5));
        Deer d = new Deer();
        Animals ad = new Animals();
        ad.eat();
        d.eat();
    }
}
