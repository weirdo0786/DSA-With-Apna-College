package Strings;
import java.util.*;
public class shortestPath {
    static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        int x = 0, y = 0;
        for (int i=0;i<str.length(); i++){
            if(str.charAt(i)=='E'){
                x++;
            }
            else if (str.charAt(i)=='W'){
                x--;
            } else if (str.charAt(i)=='N') {
                y++;
            }
            else{
                y--;
            }
        }
        int z = x*x + y*y;
        System.out.println( Math.sqrt(z));
    }
}
