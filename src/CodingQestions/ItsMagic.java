package CodingQestions;

import java.util.Scanner;

public class ItsMagic {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int []arr=new int[n];
        int totSum=0;
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
            totSum+=arr[i];
        }
        int minEle=Integer.MAX_VALUE;
        int minIdx=-1;
        for (int i = 0; i < n; i++) {
            int currSum=totSum-arr[i];
            if(currSum%7==0){
                if(arr[i]<minEle){
                    minEle=arr[i];
                    minIdx=i;
                }
            }
        }
        System.out.println(minIdx);


    }
}
