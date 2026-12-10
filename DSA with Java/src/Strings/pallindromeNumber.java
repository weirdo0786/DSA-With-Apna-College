package Strings;
import java.util.*;
public class pallindromeNumber {
     static void main() {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        boolean flag = true;
        for (int i=0;i<str.length(); i++){
            if(str.charAt(i) != str.charAt(str.length()-i-1)){
               flag = false;
               break;
            }
        }
        if(flag){
            System.out.println("Pallindrome Number");
        }
        else{
            System.out.println("Not an pallindrome bnumber");
        }
    }
}
