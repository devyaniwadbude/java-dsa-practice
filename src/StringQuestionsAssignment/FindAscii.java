package StringQuestionsAssignment;

import java.util.Scanner;

public class FindAscii {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            int ascii=ch;
            System.out.println(ch+"-ascii:"+ascii);
        }
    }
}
