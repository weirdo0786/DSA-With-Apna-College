package Recursions;
import java.util.Scanner;
public class lecture01 {
    public static int factorialNum(int n){
        if(n==1){
            return 1;
        }
        return n * factorialNum(n-1);
    }
    public static void printDec(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        System.out.println(n+" ");
        printDec(n-1);
    }
    public static void printInc(int n){
        if(n==1){
            System.out.println(1);
            return;
        }
        printInc(n-1);
        System.out.println(n+" ");
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
        int n = 10;
        int res= factorialNum(n);
        System.out.print("Factorial of a number is : "+res);
        System.out.println();
        //print number in decreasing order
        System.out.println("Number in Decreasing order");
        printDec(n);
        System.out.println("Number in Increasing order");
        printInc(n);
        sc.close();
    }
}
