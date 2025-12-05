package Arrays_4;

import java.util.Random;
import java.util.Scanner;

public class DoubleArrays2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int[][] mas = new int[a][b];
        Random rand = new Random(scan.nextInt());
        for (int i = 0; i < mas.length; i++) {
            for (int j = 0; j < mas[i].length; j++) {
                mas[i][j] = rand.nextInt(-10, 11);
                System.out.print(mas[i][j] + "\t");
            }
            System.out.println();
        }
        System.out.println();
        for (int i = 0; i < b; i++) {
            int kol = 0;
            for (int j = 0; j < mas.length; j++) {
                if (mas[j][i] > 0) {
                    kol += mas[j][i];
                }
            }
            System.out.print(kol + " ");
        }
        }
    }

