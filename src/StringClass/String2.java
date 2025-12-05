package StringClass;

import java.util.Scanner;

public class String2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();
        str = str.replace(";", ".,");
        System.out.println(str);
    }
}
