package Recursions;
import java.util.Scanner;
public class sortedArray {
    public static boolean sortedFun(int[] arr, int i){
        if(i==arr.length-1){
            return true;
        }
        if(arr[i]>arr[i+1]){
            return false;
        }
        return sortedFun(arr,i+1);
    }
    static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
//        int n = sc.nextInt();
//        int[] arr = new int[n];
        int arr[] = {1,2,3,4,5};
        int count =  0;
        boolean flag = sortedFun(arr, count);
        if (flag){
            System.out.println("Sorted");
        }
        else {
            System.out.println("Unsorted");
        }
        sc.close();
    }
}
