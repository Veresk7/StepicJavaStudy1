package StringBuilderBuffer;

import java.util.Scanner;

public class sbb2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String frase = scan.nextLine();
        frase = frase.trim();
        String[] words = frase.split(" +");
        StringBuilder newFrase = new StringBuilder(words[0]);
        for (int i = 0; i < words.length-1; i++) {
            String lastWord = newFrase.toString();
            String last = lastWord.substring(lastWord.length()-1);
            for (int j = 1; j < words.length; j++) {
                String first = words[j].substring(0, 1);
                if(last.equals(first)) {
                    newFrase.append(" ").append(words[j]);
                }
            }
        }
        System.out.println(newFrase);
    }
}
