import java.util.Scanner;
public class sol {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        String str = "codeforces";
        while (t-- > 0) {
            char c = sc.next().charAt(0);
            if (str.contains(String.valueOf(c))) {
                System.out.println("YES");
            } else {
                System.out.println("NO");
            }
        }
        sc.close();
    }

}