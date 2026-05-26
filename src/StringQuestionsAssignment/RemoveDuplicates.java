package StringQuestionsAssignment;

import java.util.HashSet;
import java.util.Scanner;

public class RemoveDuplicates {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        StringBuilder ans=new StringBuilder();
        HashSet<Character> set=new HashSet<>();
        for (char ch:s.toCharArray()) {
            if(!set.contains(ch)){
                ans.append(ch);
                set.add(ch);
            }
        }
        System.out.println(ans.toString());
    }
}
