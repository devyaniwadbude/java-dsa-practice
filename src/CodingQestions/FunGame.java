package CodingQestions;

import java.util.Scanner;
// sap question
public class FunGame {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int arr[]=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        int a=0,b=n-1;
        while(a<=b){
            if(arr[a]>arr[b]){
                System.out.println(1);
                b--;
            } else if (arr[a]<arr[b]) {
                System.out.println(2);
                a++;
            }
            else{
                System.out.println(0);
                a++;b--;
            }
        }
    }
}

