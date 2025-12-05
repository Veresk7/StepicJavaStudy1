package StringClass;

import java.util.Scanner;

public class String4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();
        if (isGMailAddress(str)) {
            System.out.println("YES");
        } else {
            System.out.println("NO");
        }
    }

    public static boolean isGMailAddress(String checkStr) {
        boolean flag1 = true;
        boolean flag2 = true;
        boolean flag3 = true;
        /*int domain = checkStr.lastIndexOf('@');*/
        int firstA = checkStr.indexOf('@');
        int lastA = checkStr.lastIndexOf('@');
        String chunkString1 = checkStr.substring(lastA);
        if (!chunkString1.equals("@gmail.com")) {
            flag1 = false;
        }
        if (firstA != lastA) {
            flag2 = false;
        }
        if (firstA == 0) {
            flag3 = false;
        }
        if (flag1 && flag2 && flag3) {
            return true;
        } else {
            return false;
        }
    }
}
