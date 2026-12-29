package Recursions;

import java.util.Scanner;

public class printSumNaturalNumber {
    public static int sumNumber(int n){
        if(n==1){
            return 1;
        }
        return n + sumNumber(n-1);
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = sumNumber(n);
        System.out.println("Sum of n Natural number is : "+res);
        sc.close();
    }
}
