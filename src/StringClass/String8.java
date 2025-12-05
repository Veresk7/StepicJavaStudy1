package StringClass;

import java.util.Scanner;

public class String8 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String sentence = scan.nextLine();
        String[] words = sentence.split(" +");
        String result = " ";
        for (String word:words) {
            String letter = word.substring(0, 1);
            String lastWord = word.substring(1);
            letter = letter.toUpperCase();
            word = letter + lastWord;
            result += word;
            result += " ";
        }
        result = result.trim();
        System.out.println(result);

    }
}
