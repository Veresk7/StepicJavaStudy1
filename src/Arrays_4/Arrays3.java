package Arrays_4;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Arrays3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int masLen = scan.nextInt();
        int startRnd = scan.nextInt();
        int first = scan.nextInt();
        int second = scan.nextInt();
        int[] mas = new int[masLen];
        Random rand = new Random(startRnd);
        for (int i = 0; i < masLen; i++) {
            mas[i] = rand.nextInt(10, 21);
        }
        System.out.println(Arrays.toString(mas));
        Arrays.sort(mas, first, second+1);
        System.out.println(Arrays.toString(mas));
    }
}
