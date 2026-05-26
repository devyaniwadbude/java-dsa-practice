package StringQuestionsAssignment;

import java.util.Scanner;

public class SwapCases {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String s=sc.nextLine();
        StringBuilder ans=new StringBuilder();
        for(char ch:s.toCharArray()){
            if(Character.isUpperCase(ch)){
                ans.append(Character.toLowerCase(ch));
            }
            else{
                ans.append(Character.toUpperCase(ch));
            }
        }
        System.out.println(ans.toString());
    }
}
