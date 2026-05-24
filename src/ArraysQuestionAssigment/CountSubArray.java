package ArraysQuestionAssigment;

import javax.swing.plaf.IconUIResource;
import java.util.HashMap;
import java.util.Scanner;

public class CountSubArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter sum:");
        int k = sc.nextInt();
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0,count=0;
        map.put(sum,1);
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            if(map.containsKey(sum-k)){
                count+=map.get(sum-k);
            }
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        System.out.println(count);
    }
}
