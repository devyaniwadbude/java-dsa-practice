package StringQuestionsAssignment;

import java.util.Scanner;

public class ReplaceSpaces {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        String str=s.replace(' ','-');
        String str2=s.replace(" ","");
        System.out.println(str2);
        System.out.println(str);
    }
}
