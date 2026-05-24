package ArraysQuestionAssigment;

import java.util.Scanner;

public class KadaneAlgorithm {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int res=arr[0],maxEnd = arr[0];
        for (int i = 0; i < n; i++) {
            maxEnd=Math.max(maxEnd+arr[i],arr[i]);
            res=Math.max(maxEnd,res);
        }
        System.out.println(res);
    }
}
