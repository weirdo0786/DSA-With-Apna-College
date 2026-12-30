package Recursions;
import java.util.Scanner;
public class towerHanoi {
    static int count = 0;
    public static void towerHanoi(int n, int a, int c, int b) {
        if (n == 0) {
            return;
        }
        // Move n-1 disks from A to B
        towerHanoi(n - 1, a, b, c);
        // Move the largest disk from A to C
        System.out.println(a + " --> " + c);
        count++;
        // Move n-1 disks from B to C
        towerHanoi(n - 1, b, c, a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Number of disks : ");
        int n = sc.nextInt();
        towerHanoi(n, 1, 3, 2);
        System.out.println("Total moves: " + count);
        sc.close();
    }
}