package ArraysQuestionAssigment;

import java.util.HashMap;
import java.util.Scanner;

public class CountFrequency {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int arr[] = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        HashMap<Integer,Integer> map =new HashMap<>();
        for (int i = 0; i < n; i++) {
            map.put(arr[i],map.getOrDefault(arr[i],0)+1);
        }
        System.out.println("frequency of each element in Array is:"+map);
//        int freq[]=new int[n+1];
//        for (int i = 0; i < n; i++) {
//            freq[arr[i]] = freq[arr[i]]+1;
//        }
//        System.out.println(Arrays.toString(freq));
    }
}
