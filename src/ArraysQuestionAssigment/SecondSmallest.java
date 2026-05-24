package ArraysQuestionAssigment;

import java.util.Scanner;

public class SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int first =Integer.MAX_VALUE;
        int second = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if(arr[i]<first){
                second = first;
                first = arr[i];
            }
            else if(arr[i]>first && arr[i]<second){
                second =arr[i];
            }
        }
        System.out.println("Second smallest:"+second);
    }
}
