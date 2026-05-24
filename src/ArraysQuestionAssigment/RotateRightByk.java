package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class RotateRightByk {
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
        reverse(arr,n-k,n-1);
        reverse(arr,0,n-k-1);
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
        int k=sc.nextInt();
        rotate(arr,k,n);
        System.out.println(Arrays.toString(arr));
//        k=k%n;   ***only when lenght is small otherwise giving time limit exceed
//        while(k>0){
//            int last=arr[n-1];
//            for (int i = n-1; i>0; i--) {
//                arr[i]=arr[i-1];
//            }
//            arr[0]=last;
//            k--;
//        }
//        System.out.println(Arrays.toString(arr));
    }
}
