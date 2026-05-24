package ArraysQuestionAssigment;

import java.util.HashSet;
import java.util.Scanner;

public class Intersection {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array1:");
        int n1 = sc.nextInt();
        int arr1[] = new int[n1];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }
        System.out.println("enter size of array2:");
        int n2 = sc.nextInt();
        int arr2[] = new int[n2];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }
        HashSet<Integer> set1 =new HashSet<>();
        for(int ele:arr1){
            set1.add(ele);
        }
        HashSet<Integer> ans=new HashSet<>();
        for(int ele:arr2){
            if(set1.contains(ele))
                ans.add(ele);
        }
        System.out.println(ans);
    }
}
