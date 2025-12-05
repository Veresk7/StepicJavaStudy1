package MassivsAndMethods;

import java.util.Random;
import java.util.Scanner;

public class MassivsAndMethods1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[][] mas = new int[scan.nextInt()][scan.nextInt()];
        long seed = scan.nextLong();
        initArray(mas, seed);
        printArray(mas);
        System.out.println();
        printMaxIndex(mas);
    }

    public static int[][] initArray(int[][] arr, long rnd) {
        Random fill = new Random(rnd);
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                arr[i][j] = fill.nextInt(0, 11);
            }
        }
        return arr;
    }

    public static void printArray(int arr[][]) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static void printMaxIndex(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            int a = arr[i][0];
            int ind = 0;
            for (int j = 0; j < arr[i].length; j++) {
                if (a < arr[i][j]) {
                    a = arr[i][j];
                    ind = j;
                }
            }
            System.out.print(ind + " ");
        }
    }

}
