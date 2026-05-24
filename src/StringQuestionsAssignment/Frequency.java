package StringQuestionsAssignment;

import java.util.HashMap;
import java.util.Scanner;

public class Frequency {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        HashMap<Character,Integer> map=new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        System.out.println(map);


        int freq[]=new int[128];
        for (int i = 0; i < s.length(); i++) {
            freq[s.charAt(i)]=freq[s.charAt(i)]+1;
        }
        for (int i = 0; i < freq.length; i++) {
            if(freq[i]>0){
                System.out.println((char)i +"="+freq[i]);
            }
        }
    }
}
