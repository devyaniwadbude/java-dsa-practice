package ArraysQuestionAssigment;

import java.util.Scanner;

public class CompareArray {
    static boolean isEqual(int []arr1,int []arr2){
        int n=arr1.length,m=arr2.length;
        if(n!=m) return false;
        else {
            for (int i = 0; i <n; i++) {
                 if(arr1[i]!=arr2[i]) return false;
            }
        }
        return true;
    }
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
        System.out.println(isEqual(arr1,arr2));
    }
}
