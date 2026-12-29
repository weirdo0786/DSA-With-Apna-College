package Recursions;

import java.util.Scanner;

public class xPowerN {
    public static int xPowerN(int x, int n){
        if(n==0){
            return 1;
        }
        return x * xPowerN(x,n-1);
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        int n = sc.nextInt();
        int res = xPowerN(x,n);
        System.out.println(res);
        sc.close();
    }
}
