package CodingQestions;
//capgemini
public class ToggleNum {
    public static void main(String[] args) {
        int n=10;
        int bitLen=Integer.toBinaryString(n).length();
        System.out.println(bitLen);
        int mask=(1<<bitLen)-1;
        System.out.println(mask);
        int result= n^mask;
        System.out.println(result);
    }
}
