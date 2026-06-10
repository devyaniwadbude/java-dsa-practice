package ArraysQuestionAssigment;

import java.util.Scanner;

public class TotalSum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        int sum=0;
        System.out.println("enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
            sum+=arr[i];
        }
        // Use Arrays.stream to create IntStream and sum it
        // return Arrays.stream(arr).sum();
        System.out.println("sum:"+sum);
    }
}
