package TwoPointer;

import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int i=0;
        for (int j = 1; j < n; j++) {
                if(arr[i]!=arr[j]){
                    i++;
                    arr[i]=arr[j];
                }
        }
        for (int j = 0; j < i+1; j++) {
            System.out.print(arr[j]+" ");
        }
    }
}
