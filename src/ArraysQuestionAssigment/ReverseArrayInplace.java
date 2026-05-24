package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class ReverseArrayInplace {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i=0,j=n-1;
        while(i<j){
            int temp=arr[j];
            arr[j]=arr[i];
            arr[i]=temp;
            i++;j--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
