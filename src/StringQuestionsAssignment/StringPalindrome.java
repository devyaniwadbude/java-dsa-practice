package StringQuestionsAssignment;

import java.util.Scanner;

public class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.next();
        String newstr="";
        for (int i = s.length()-1; i >=0; i--) {
            newstr=newstr+s.charAt(i);
        }
        System.out.println(s.equals(newstr)?"palindrome":"not palindrome");
    }
}
