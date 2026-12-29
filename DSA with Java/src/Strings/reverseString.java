package Strings;
import java.util.Scanner;
public class reverseString {
    public static String reverseWords(String s){
        String[] words = s.trim().split("\\s+");
        StringBuilder result = new StringBuilder();
        for (int i=words.length-1;i>=0;i--){
            result.append(words[i]);
            if (i > 0) {
                result.append(" ");
            }
        }
        return result.toString();
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = "the sky is blue";
        String result = reverseWords(s);
        System.out.println(result);
    }
}
