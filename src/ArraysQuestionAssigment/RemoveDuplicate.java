package ArraysQuestionAssigment;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class RemoveDuplicate {
    static int removeDup(int arr[],int n){
        Arrays.sort(arr);
        int idx=1;
        for (int i = 1; i < n; i++) {
            if(arr[i]!=arr[i-1]){
                arr[idx++]=arr[i];
            }
        }
        return idx;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int newSize=removeDup(arr,n);
        for (int i = 0; i < newSize; i++) {
            System.out.print(arr[i]+" ");
        }
    }
}
