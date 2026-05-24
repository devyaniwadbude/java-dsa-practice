package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class ShiftLeft {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("arr before shift:" + Arrays.toString(arr));
        int last=arr[0];
        for (int i = 0; i < n-1; i++) {
            arr[i]=arr[i+1];
        }
        arr[n-1]=last;
        System.out.println("array after one shift by left:"+Arrays.toString(arr));
    }
}
