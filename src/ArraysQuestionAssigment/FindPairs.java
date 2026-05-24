package ArraysQuestionAssigment;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class FindPairs {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements of array:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("enter sum");
        int sum = sc.nextInt();
        Arrays.sort(arr);
//        HashMap<Integer, Integer> s = new HashMap<>();
//        for (int i = 0; i < n; i++)  s.put(arr[i], 0);
//        for (int j = 0; j < n; j++){
//            if (s.containsKey(sum - arr[j]))
//                System.out.println(sum - arr[j] + " " + arr[j]);
//        }
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int curSum = arr[left] + arr[right];

            if (sum == curSum) {
                System.out.println(arr[left] + " " + arr[right]);
                left++;
                right--;
            }
            else if (curSum < sum) {
                left++;
            }
            else {
                right--;
            }
        }
    }
}
