package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class SeparateEvenOdd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int evenCount=0,oddCount =0;
        for (int num:arr) {
            if(num%2==0) evenCount++;
            else oddCount++;
        }

        int even[]=new int[evenCount];
        int odd[]=new int[oddCount];
        int i=0,j=0;
        for (int num:arr) {
            if(num%2==0) even[i++]=num;
            else odd[j++]=num;
        }
        System.out.println("even :"+ Arrays.toString(even));
        System.out.println("odd :"+ Arrays.toString(odd));

    }
}
