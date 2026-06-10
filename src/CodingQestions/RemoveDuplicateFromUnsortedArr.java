package CodingQestions;

import java.util.ArrayList;
import java.util.Scanner;

public class RemoveDuplicateFromUnsortedArr {
//    public List<Integer> removeDuplicates(int[] arr) {  // O(n) time complexity
//        HashMap<Integer, Boolean> seen = new HashMap<>();
//        List<Integer> result = new ArrayList<>();
//
//        // Traverse each element
//        for (int val : arr) {
//            // If not already seen, add to result
//            if (!seen.containsKey(val)) {
//                result.add(val);
//                seen.put(val, true);
//            }
//        }
//
//        return result;
//    }
    public static ArrayList<Integer> removeDuplicate(int []arr){  // O(n^2) complexity
        ArrayList<Integer> list=new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            boolean found=false;
            for (int j = 0; j < list.size(); j++) {
                if(arr[i]==arr[j]){
                    found = true;
                    break;
                }
            }
            if(!found) list.add(arr[i]);
        }
        return list;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter size of array:");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.println("enter elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        ArrayList<Integer> ans=removeDuplicate(arr);
        for (int num: ans) {
            System.out.println(num);
        }
    }
}
