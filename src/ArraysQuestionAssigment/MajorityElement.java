package ArraysQuestionAssigment;

import java.util.HashMap;
import java.util.Scanner;

public class MajorityElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int num:arr) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for(int ele:map.keySet()){
            if(map.get(ele)>arr.length/2){
                System.out.println(ele);
            }
        }
        System.out.println(arr[0]);
    }
}
