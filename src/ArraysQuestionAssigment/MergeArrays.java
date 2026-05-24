package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class MergeArrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array1:");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("enter size of array2:");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
        int arr[]=new int[n1+n2];
        for (int i = 0; i < n1; i++) {
            arr[i]=arr1[i];
        }
        for (int i = n1; i < arr.length; i++) {
            arr[i]=arr2[i];
        }
        System.out.println(Arrays.toString(arr));
    }
}
