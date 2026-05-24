package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class ReplaceSpecificEle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter number:");
        int num=sc.nextInt();
        System.out.println("enter new number:");
        int newNum = sc.nextInt();
        for (int i = 0; i < n; i++) {
            if(arr[i]==num){
                arr[i]=newNum;
            }
        }
        System.out.println(Arrays.toString(arr));
    }
}
