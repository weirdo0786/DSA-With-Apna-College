package Recursions;
import java.util.Scanner;
public class fibonacciNumber {
    public static int fibonacciNumber(int n){
        if(n==0 || n==1){
            return n;
        }
        return fibonacciNumber(n-1) + fibonacciNumber(n-2);

    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = fibonacciNumber(n);
        System.out.println(res);
        sc.close();
    }
}
