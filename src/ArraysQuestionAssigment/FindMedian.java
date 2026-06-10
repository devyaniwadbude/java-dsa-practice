package ArraysQuestionAssigment;

import java.util.Scanner;

public class FindMedian {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        if(n%2==0){
            int idx1=(n/2)-1;
            int idx2=n/2;
            System.out.println((double) (arr[idx2]+arr[idx1])/2);
        }else{
            System.out.println(arr[n/2]);
        }
    }
}
