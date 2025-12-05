package StringBuilderBuffer;

import java.util.Scanner;

public class StringBuffer3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        String str = primer(a, b);
        System.out.println(str);
    }

    public static String primer (int a, int b) {
        StringBuilder primCount = new StringBuilder();
        int c = a+b;
        primCount.append(a).append(" + ").append(b).append(" = ").append(c);
        String result = primCount.toString();
        return result;
    }
}
