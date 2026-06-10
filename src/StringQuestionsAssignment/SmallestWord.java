package StringQuestionsAssignment;

import java.util.Scanner;

public class SmallestWord {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        String words[]=s.trim().split("\\s+");
        String smallest=words[0];
        for(String word:words){
            if(word.length()<smallest.length()){
                smallest=word;
            }
        }
        System.out.println(smallest);
    }
}
