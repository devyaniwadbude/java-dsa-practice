package ArraysQuestionAssigment;

import java.util.Scanner;

public class FindLastOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter key:");
        int key = sc.nextInt();
        int last=-1;
        for (int i = 0; i < n; i++) {
            if(arr[i]!=key) continue;
            last=i;
        }
        System.out.println("last index of key:"+last);
    }
}
