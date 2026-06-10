package ArraysQuestionAssigment;

import java.util.ArrayList;
import java.util.Scanner;

public class AddingElements {
    public static int[] insertAtBeginning(int arr[],int x){
        int[] newArr = new int[arr.length + 1];
        newArr[0] = x;
        for (int i = 0; i < arr.length; i++) {
            newArr[i + 1] = arr[i];
        }
        return newArr;
    }
    public static int[] insertAtEnding(int arr[],int x){
        int[] newArr = new int[arr.length + 1];
        newArr[newArr.length-1] = x;
        return newArr;
    }
//    public static ArrayList<Integer> insertAtPosition(int arr[],int x,int pos){
//
//    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.printf("enter element to be insert");
        int x=sc.nextInt();
        int []newArr=insertAtBeginning(arr,x);
        int []newArr1=insertAtEnding(arr,x);

    }
}
