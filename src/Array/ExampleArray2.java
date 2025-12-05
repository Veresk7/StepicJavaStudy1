package Array;

import java.util.Random;
import java.util.Scanner;

public class ExampleArray2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        double[] arr = new double[a];
        int b = scan.nextInt();
        Random rand = new Random(b);
        double srednee = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextDouble(0, 5);
            System.out.printf("%.2f ", arr[i]);
            srednee +=arr[i];
            }
        srednee = srednee / arr.length;
        System.out.println();
        System.out.printf("%.2f", srednee);
        System.out.println();
                for (int i = 0; i < arr.length ; i++) {
            if (arr[i] > srednee) {
                arr[i] = srednee;
            }
            System.out.printf("%.2f ", arr[i]);
        }
        System.out.println();
    }
}
