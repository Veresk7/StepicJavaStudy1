package StringBuilderBuffer;

import java.util.Scanner;

public class sbb4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String phrase = scan.nextLine();
        boolean flag = false;
        int sum = 0;
        StringBuilder primer = new StringBuilder();
        for (int i = 0; i < phrase.length(); i++) {
            if(Character.isDigit(phrase.charAt(i))) {
                sum += phrase.charAt(i) - '0';
                primer.append(phrase.charAt(i)).append("+");
                flag = true;
            }
        }
        if (flag) {
            //String newPrimer = primer.toString();
            //newPrimer = newPrimer.trim();
            //primer = new StringBuilder(newPrimer);
            primer.replace(primer.length()-1, primer.length(), "=");
            primer.append(sum);
            System.out.println(primer);
        } else {
            System.out.println("ERROR");
        }

    }
}
