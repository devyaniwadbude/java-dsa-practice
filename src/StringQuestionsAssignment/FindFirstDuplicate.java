package StringQuestionsAssignment;

import java.util.HashMap;
import java.util.Scanner;

public class FindFirstDuplicate {
    static char duplicate(String s,HashMap<Character,Integer> map){
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            map.put(ch,map.getOrDefault(ch,0)+1);
        }
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            if(map.get(ch)>1){
                return ch;
            }
        }
        return '-';
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        HashMap<Character,Integer> map=new HashMap<>();
        char dup=duplicate(s,map);
        System.out.println(dup);
    }
}
