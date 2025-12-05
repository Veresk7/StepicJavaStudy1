package Arrays_4;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Arrys2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int startRandom = scan.nextInt();
        Random rand = new Random(startRandom);
        double[] mas = new double[a];
        double max = 0;
        double sumMinMax;
        for (int i = 0; i < a; i++) {
            mas[i] = rand.nextDouble(0, 2);
            if(max < mas[i]) max = mas[i];
        }
        double min = mas[0];
        for (int i = 0; i < a; i++) {
            if(min > mas[i]) min = mas[i];
        }
        sumMinMax = min + max;
        String str = Arrays.toString(mas);
        System.out.println(str);
        System.out.println(sumMinMax);
    }
}
