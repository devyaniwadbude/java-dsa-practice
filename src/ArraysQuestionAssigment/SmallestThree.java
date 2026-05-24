package ArraysQuestionAssigment;

import java.util.Scanner;

public class SmallestThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int first=Integer.MAX_VALUE;
        int second=Integer.MAX_VALUE;
        int third =Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if(arr[i]<first){
                third=second;
                second = first;
                first = arr[i];
            }
            else if(arr[i]>first && arr[i]<second ){
                third = second;
                second =arr[i];
            } else if (arr[i]>first && arr[i]>second && arr[i]<third) {
                third = arr[i];
            }
        }
        System.out.println("first smallest: "+first+"\nsecond smallest: "+second+"\nthird smallest:"+third);
    }
}
