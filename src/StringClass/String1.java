package StringClass;

import java.util.Scanner;

public class String1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String string1 = scan.nextLine();
        String string2 = scan.nextLine();
        String string3 = scan.nextLine();
        String buffer = string1;

        if(string1.compareTo(string2) > 0) {
            string1 = string2;
            string2 = buffer;
        }
        if(string2.compareTo(string3) > 0) {
            buffer = string2;
            string2 = string3;
            string3 = buffer;
        }
        if (string1.compareTo(string3) > 0) {
            buffer = string1;
            string1 = string3;
            string3 = buffer;
        }
        System.out.println(string1);
        System.out.println(string2);
        System.out.println(string3);
    }
}
