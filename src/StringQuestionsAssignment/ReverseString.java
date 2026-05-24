package StringQuestionsAssignment;

import java.util.Scanner;

public class ReverseString {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter string:");
        String s=sc.next();
        String newstr="";
        for (int i = s.length()-1; i >=0; i--) {
            newstr=newstr+s.charAt(i);
        }
        System.out.println(newstr);

//        char ch[]=s.toCharArray(); time-0(n) space-0(1)
//        int r=0,l=s.length()-1;
//        while (r<l){
//            char temp=ch[l];
//            ch[l]=ch[r];
//            ch[r]=temp;
//            r++;l--;
//        }
//        System.out.println(new String(ch));
    }
}
