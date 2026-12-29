package Recursions;
import java.util.Scanner;
public class removeDuplicateString {
    public static void removeDuplicates(String str, int idx, StringBuilder newStr, boolean map[]){
        if(idx == str.length()){
            System.out.println(newStr);
            return;
        }
        char currChar = str.charAt(idx);
        if(map[currChar - 'a']){
            removeDuplicates(str,idx+1,newStr,map);
        } else{
            map[currChar-'a'] = true;
            removeDuplicates(str,idx+1,newStr.append(currChar), map);
        }
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = "sachingupta";
        removeDuplicates(str, 0, new StringBuilder(""), new boolean[26]);
    }
}
