package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class ReplaceNegative {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if(arr[i]<0) arr[i]=0;
        }
        System.out.println(Arrays.toString(arr));
    }
}
