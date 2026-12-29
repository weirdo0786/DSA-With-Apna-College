package Recursions;
import java.util.Scanner;
public class tillingProblem {
    public static int tillingProblem(int n){ //2 * n - floor size
        if(n==0 || n==1){
            return 1;
        }
        //Vertical Choice
        int fnm1 = tillingProblem(n-1);
        int fmn2 = tillingProblem(n-2);

        return fnm1+fmn2;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int res = tillingProblem(n);
        System.out.println(res);
        sc.close();
    }
}
