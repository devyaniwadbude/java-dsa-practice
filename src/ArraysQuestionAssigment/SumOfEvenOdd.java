package ArraysQuestionAssigment;

import java.util.Scanner;

public class SumOfEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int evenSum=0,oddSum=0;
        for (int i = 0; i < n; i++) {
            if(arr[i]%2==0) evenSum+=arr[i];
            else oddSum+=arr[i];
        }
        System.out.println("even sum:"+evenSum+"\nodd sum:"+oddSum);
    }
}
