package Arrays_4;

import java.util.Random;
import java.util.Scanner;

public class DoubleArrays1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[][] mas = new int[scan.nextInt()][scan.nextInt()];
        Random rand = new Random(scan.nextInt());
        int max = mas[0][0];
        for (int i = 0; i < mas.length; i++) {
            for (int j = 0; j < mas[i].length; j++) {
                mas[i][j] = rand.nextInt(-5, 5);
                if (mas[i][j] > max) max = mas[i][j];
                System.out.print(mas[i][j] + "\t");
            }
            System.out.println();
        }
        int kol = 0;
        for (int i = 0; i < mas.length; i++) {
            for (int j = 0; j < mas[i].length; j++) {
                if (mas[i][j] == max) kol++;
            }
        }
        System.out.println(max + " " + kol);
    }
}
