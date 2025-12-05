package StringClass;

import java.util.Scanner;

public class String3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str1 = scan.nextLine();
        String str2 = scan.nextLine();
        String str3 = scan.nextLine();
        String newString = cut(str1) + cut(str2) + cut(str3);
        System.out.println(newString);
    }

    public static String cut(String str) {
        int firstSemicolonPoint = str.indexOf(';');
        int lastSemicolonPoint = str.lastIndexOf(';');
        String chankString = str.substring(firstSemicolonPoint+1, lastSemicolonPoint);
        return chankString;
    }

}
