package StringClass;

import java.util.Scanner;

public class String7 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String frase = scan.nextLine();
        String controlWord = scan.nextLine();
        frase = frase.trim();
        String[] words = frase.split(" +");
        String result = " ";
        for(String word:words) {
            if(!word.equals(controlWord)) {
                result += word;
                result += " ";
            }
        }
        result = result.trim();
        System.out.println(result);

    }
}
