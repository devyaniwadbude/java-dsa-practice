package StringQuestionsAssignment;

import java.util.Scanner;

public class IsStringsRotationOfEach {
    public static boolean areRotate(String s,String goal){
        if(s.length()!=goal.length());
        for (int i = 0; i < s.length(); i++) {
            String st=s.substring(i)+s.substring(0,i);
            if(st.equals(goal)) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.nextLine();
        System.out.println("enter another string:");
        String goal=sc.nextLine();
        System.out.println(areRotate(s,goal));
    }
}
