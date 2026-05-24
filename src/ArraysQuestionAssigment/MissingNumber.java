package ArraysQuestionAssigment;

import java.util.Scanner;

public class MissingNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        long count=0;
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            count+=arr[i];
        }
        n=n+1;
        long sum=n*(n+1)/2 ;
        System.out.println((int) sum-count);
    }
}
