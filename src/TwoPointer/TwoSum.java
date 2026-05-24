package TwoPointer;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;

public class TwoSum {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int nums[]={1,0,1,0,1,0};
//        int i=0,j=0;
//        while(i < arr.length){
//            if(arr[i]!=0){
//                int temp=arr[i];
//                arr[i]=arr[j];
//                arr[j]=temp;
//                j++;
//            }i++;
//        }
        int s=0,e=0;
        while(s < nums.length){
            if(nums[s]!=0){
                int temp=nums[s];
                nums[s] =nums[e];
                nums[e]=temp;
                e++;
            }s++;
        }
        System.out.println(Arrays.toString(nums));
    }
}
