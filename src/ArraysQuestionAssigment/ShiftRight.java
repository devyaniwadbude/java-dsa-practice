package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class ShiftRight {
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
        int last=arr[n-1];
        for (int i = n-1; i>0; i--) {
            arr[i]=arr[i-1];
        }
        arr[0]=last;
        System.out.println("array after one shift by right:"+Arrays.toString(arr));
    }
}
