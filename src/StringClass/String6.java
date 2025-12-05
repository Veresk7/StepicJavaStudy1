package StringClass;

import java.util.Scanner;

public class String6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String str = scan.nextLine();
        str = str.trim();
        String[] words = str.split(" +");
        String longest = words[0];
        for (String word:words) {
            if (longest.length() < word.length()) {
                longest = word;
            }
        }
        System.out.println(longest);
    }
}
