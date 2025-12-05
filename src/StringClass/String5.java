package StringClass;

import java.util.Scanner;

public class String5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();
        System.out.println(delCom(str));
    }

    public static String delCom(String str) {
        int lastPoint = str.lastIndexOf('.');
        String chunkString = str.substring(lastPoint);
        if (chunkString.equals(".com")) {
            return str.substring(0, lastPoint);
        }
        return str;
    }


}
