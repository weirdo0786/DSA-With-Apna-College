package Recursions;
import java.util.Scanner;
public class friendsPairingProblem {
    public static int friendsPairing(int n){
        //base case
        if(n==1 || n==2){
            return n;
        }
        //Choice - Single
        int fnm1 = friendsPairing(n-1);
        //Choice - Pairing
        int fnm2 = (n-1)*friendsPairing(n-2);
        return  fnm1+fnm2;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = friendsPairing(n);
        System.out.println(res);
        sc.close();
    }
}
