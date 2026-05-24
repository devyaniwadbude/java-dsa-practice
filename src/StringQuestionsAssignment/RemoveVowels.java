package StringQuestionsAssignment;

import java.util.Scanner;

public class RemoveVowels {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        String str=s.replaceAll("[aeiouAEOUI]","");
        System.out.println(str);
    }
}
