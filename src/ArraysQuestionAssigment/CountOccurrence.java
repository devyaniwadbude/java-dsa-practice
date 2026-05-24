package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class CountOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int key=sc.nextInt();
        int count =0;
        for (int i = 0; i < n; i++) {
            if(arr[i]==key)  count++;
        }
        System.out.println("occurrence of "+key +" in array is:" +count);


    }
}
