package ArraysQuestionAssigment;

import java.util.Arrays;
import java.util.Scanner;

public class RearrangeArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int posCount=0,negCount =0;
        for (int num:arr) {
            if(num>=0) posCount++;
            else negCount++;
        }

        int pos[]=new int[posCount];
        int neg[]=new int[negCount];
        int i=0,j=0;
        for (int num:arr) {
            if(num>=0) pos[i++]=num;
            else neg[j++]=num;
        }
        int a=0,b=0;
        for (int k = 0; k < n; k++) {
            if(k%2==0){
                arr[k]=pos[a++];
            }
            else arr[k]=neg[b++];
        }
        System.out.println(Arrays.toString(arr));
    }
}
