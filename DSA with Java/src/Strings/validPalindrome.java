package Strings;
import java.util.*;
public class validPalindrome {
    public static boolean isPalindrome(String str){
        str = str.replaceAll("[^a-zA-Z0-9]", "");
        str = str.toLowerCase();
        System.out.println(str);
        String res = "";
        for (int i=0;i<str.length();i++){
            res = str.charAt(i) + res;
        }
        System.out.println(res);
        if(res.equals(str)){
            return true;
        }
        return false;
    }
    static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        boolean flag = isPalindrome(str);
        if(flag){
            System.out.println("True , It is a Pallindrome Number");
        }else{
            System.out.println("False : It is not Pallindrome Number");
        }

    }
}
