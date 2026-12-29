package Recursions;

import java.util.Scanner;

public class firstOccurence {
    public static int firstOccurence(int[] arr, int i, int key){
        if(i==arr.length){
            return -1;
        }
        if(key==arr[i]){
            return i;
        }
        return firstOccurence(arr,i+1,key);
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {4,5,6,7,5,9,18,40,56,18};
        int key = 18;
        int i =0;
        int res = firstOccurence(arr, i, key);
        System.out.println(res);
        sc.close();
    }
}
