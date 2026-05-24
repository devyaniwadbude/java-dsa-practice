package StringQuestionsAssignment;

import java.util.Scanner;

public class CountWords {
    static int countWord(String s){
        if(s.isEmpty() || s==null) return 0;
        int count=0;
        boolean isWord=false;
        for (char ch:s.toCharArray()) {
            if(Character.isLetterOrDigit(ch)){
                if(!isWord){
                    count++;
                    isWord=true;
                }
            }else isWord=false;
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        System.out.println(countWord(s));
        String word[]=s.trim().split("\\s+");
        int wordCount = (s.trim().isEmpty())?0: word.length;
        System.out.println(wordCount);
    }
}
