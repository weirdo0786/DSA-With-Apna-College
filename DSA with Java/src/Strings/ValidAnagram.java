package Strings;
import java.util.Scanner;
import java.util.*;
public class ValidAnagram {
    public static  boolean isAnagram(String s, String t) {
        if(s.length() != t.length()){
            return false;
        }
        char ch1[] = s.toCharArray();
        char ch2[] = t.toCharArray();
        Arrays.sort(ch1);
        Arrays.sort(ch2);
        return Arrays.equals(ch1, ch2);
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        String t = sc.next();
        boolean flag = isAnagram(s,t);
        if(flag){
            System.out.println("Valid Anagram");
        }
        else{
            System.out.println("Invalid Anagram");
        }
    }
}
