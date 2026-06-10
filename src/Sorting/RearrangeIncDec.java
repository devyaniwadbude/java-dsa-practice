package Sorting;

import java.util.Arrays;
import java.util.Scanner;

//REARRANGE ARRAY IN INCREASING AND DECREASING ORDER
//FIRST HALF IN ASCENDING AND LAST HALF IN DESCENDING ORDER
public class RearrangeIncDec {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
        Arrays.sort(arr);
        int i=n/2,j=n-1;
        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            i++;j--;
        }
        System.out.println(Arrays.toString(arr));
    }
}
