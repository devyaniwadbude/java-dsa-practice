package CodingQestions;

import java.util.Arrays;
//move zeroes
public class ChocolateFactory {
    public static void main(String[] args) {

        int arr[]={3,5,0,0,4};
        int n=arr.length;
        int idx=0;
        for(int i=0;i<n;i++){
            if(arr[idx]!=0){
                arr[idx++]=arr[i];
            }
        }
        while(idx<n){
            arr[idx++]=0;
        }
//        int n=arr.length;
//        int idx=0;
//        for (int i = 0; i < n; i++) {
//            if (arr[i] != 0) {
//                arr[idx++] = arr[i];
//            }
//        }
//        while(idx<n){
//            arr[idx++]=0;
//        }

        System.out.println(Arrays.toString(arr));
    }
}
