package StringQuestionsAssignment;

import java.util.Scanner;

public class LengthOfString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        int len=0;
        for(char ch:s.toCharArray()){
            len++;
        }
        System.out.println(len);
    }
}
