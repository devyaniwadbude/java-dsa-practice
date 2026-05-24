package StringQuestionsAssignment;

import java.util.Scanner;

public class CountVowelCons {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        int countVowel =0,countCons = 0;
        for (int i = 0; i < s.length(); i++) {
            char ch=s.charAt(i);
            if(ch=='a'|| ch=='e' || ch=='o'|| ch=='u' || ch=='i' || ch=='A'|| ch=='E' || ch=='O'|| ch=='U' || ch=='I'){
                countVowel++;
            }
            else countCons++;
        }
        System.out.println("vowel count:"+countVowel+"\nconsonants count:"+countCons);
    }
}
