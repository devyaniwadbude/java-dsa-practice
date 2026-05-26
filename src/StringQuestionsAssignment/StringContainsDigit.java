package StringQuestionsAssignment;

import java.util.Scanner;

public class StringContainsDigit {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        boolean flag=false;
        for (int i = 0; i < s.length(); i++) {
            if(Character.isDigit(s.charAt(i))) flag=true;
        }
        System.out.println(flag);
    }
}
