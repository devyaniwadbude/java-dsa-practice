package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class SortAscending {
    static void sortAsc(int arr[],int n){
        for (int i = 0; i < n; i++) {
            for (int j = i+1; j < n; j++) {
                 if(arr[i]>arr[j]){
                     int temp=arr[i];
                     arr[i]=arr[j];
                     arr[j]=temp;
                 }
            }
        }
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
        sortAsc(arr,n);
        System.out.println("Array after sort in ascending order: "+Arrays.toString(arr));
    }
}
