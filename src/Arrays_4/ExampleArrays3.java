package Arrays_4;

import java.util.Random;
import java.util.Scanner;

public class ExampleArrays3 {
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

        for(int i = 0; i < mas.length; i++) {
            int ind = 0;
            boolean flag = false;
            for (int j = 0; j < mas[i].length; j++) {
                if(mas[i][j] < 0) {
                    ind = j;
                    flag = true;
                    break;
                }
            }
            if(flag) {
                System.out.println(ind);
            } else {
                System.out.println("NO");
            }

        }
    }
}
