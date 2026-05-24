package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class RotateLeftByk {
    static void reverse(int arr[],int i,int j){
        while(i<j){
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
            i++;j--;
        }
    }
    static void rotate(int arr[],int k,int n){
        k=k%n;
        reverse(arr,0,k-1);
        reverse(arr,k,n-1);
        reverse(arr,0,n-1);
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
        System.out.printf("Enter k:");
        int k = sc.nextInt();
        rotate(arr, k, n);
        System.out.println(Arrays.toString(arr));
    }
}
