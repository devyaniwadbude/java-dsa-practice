package StringQuestionsAssignment;

import java.util.Scanner;

public class LargestWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String words[]=s.split(" ");
        String largest="";
        for(String word:words){
            if(word.length()>largest.length()){
                largest=word;
            }
        }
        System.out.println(largest);
    }
}
