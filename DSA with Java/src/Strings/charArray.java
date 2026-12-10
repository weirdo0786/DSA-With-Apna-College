package Strings;
import java.util.Scanner;
public class charArray {
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "abcd";
        char ch[] = str.toCharArray();
        char ch1[] = {'a','b','c','d'};
        String str1 = new String("Sachin");
        System.out.println(str1);
        for (int i = 0; i < str.length(); i++) {
            System.out.println(ch[i]);
        }
        System.out.println(ch);
        String strx = "Black : friday";
        for (int i=0;i<strx.length(); i++){
            System.out.print(strx.charAt(i)+" ");
        }
        System.out.println();
        System.out.println("Length of the string is : "+strx.length());
        char c = 'z';
        System.out.println(c-10);
        System.out.println('z'-10);
    }
}

