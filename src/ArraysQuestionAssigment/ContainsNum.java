package ArraysQuestionAssigment;

import java.util.Scanner;

public class ContainsNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int key = sc.nextInt();
        boolean isContains=false;
        for (int i = 0; i < n; i++) {
            if(arr[i]==key){
                isContains=true;
            }
        }
        System.out.println((isContains)?"array contains the key":"array does not contains the key");
    }
}
