package StringBuilderBuffer;

import java.util.Scanner;

public class Sbb1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String frase = scan.nextLine();
        frase = frase.trim();
        String[] words = frase.split(" +");
        StringBuilder newFrase = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            int ind = words[i].indexOf("z");
            if(ind > -1) {
                words[i] = "ERROR";
                }
            newFrase.append(" ").append(words[i]);
        }
        frase = newFrase.toString();
        frase = frase.trim();
        System.out.println(frase);
    }
}
