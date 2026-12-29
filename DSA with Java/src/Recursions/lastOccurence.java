package Recursions;

import java.util.Scanner;

public class lastOccurence {
    public static int lastOccurence(int[] arr, int i, int key){
        if(i==arr.length){
            return -1;
        }
        int isFound = lastOccurence(arr,i+1,key);
        if(isFound != -1){
            return isFound;
        }
        if(key==arr[i]){
            return i;
        }
        return isFound;
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = {4,5,6,7,5,9,18,40,56,18};
        int key = 18;
        int i =0;
        int res = lastOccurence(arr, i, key);
        System.out.println(res);
        sc.close();
    }
}
