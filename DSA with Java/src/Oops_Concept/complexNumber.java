package Oops_Concept;

class Complex{
    int real;
    int imaginary;
    Complex(int real, int imaginary){
        this.real = real;
        this.imaginary = imaginary;
    }
    Complex add(Complex b){
        Complex ans = new Complex(0,0);
        ans.real = real + b.real;
        ans.imaginary = imaginary + b.imaginary;

        return ans;
    }

    Complex subtract(Complex c){
        Complex ans = new Complex(0,0);
        ans.real = real - c.real;
        ans.imaginary = imaginary - c.imaginary;

        return ans;
    }
    Complex multiply(Complex d){
        Complex ans = new Complex(0,0);
        ans.real = real * d.real - imaginary * d.imaginary;
        ans.imaginary = real*d.imaginary + d.real*imaginary;

        return ans;
    }
    void display(){
        System.out.println(real+"+"+imaginary+"i");
    }
}
public class complexNumber {
    static void main(String[] args) {
        Complex a = new Complex(10,7);
        Complex b = new Complex(4,5);
        Complex result1 = a.add(b);
        Complex result2 = a.subtract(b);
        Complex result3 = a.multiply(b);
        result1.display();
        result2.display();
        result3.display();

    }
}
