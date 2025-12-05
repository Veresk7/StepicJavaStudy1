package MassivsAndMethods;

import java.util.Random;
import java.util.Scanner;

public class MasAndMeth3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[][] mas = new int[scan.nextInt()][scan.nextInt()];
        long seed = scan.nextLong();
        int ind = scan.nextInt();
        initArray(mas, seed);
        printArray(mas);
        System.out.println();
        mas = deleteRow(mas, ind);
        printArray(mas);
    }

    public static void initArray(int[][] mas, long seed) {
        Random rand = new Random(seed);
        for (int i = 0; i < mas.length; i++) {
            for (int j = 0; j < mas[i].length; j++) {
                mas[i][j] = rand.nextInt(0, 11);
            }
        }
    }

    public static void printArray(int[][] mas) {
        for (int i = 0; i < mas.length; i++) {
            for (int j = 0; j < mas[i].length; j++) {
                System.out.print(mas[i][j] + "\t");
            }
            System.out.println();
        }
    }

    public static int[][] deleteRow(int[][] mas, int deletePoint) {
        if (deletePoint < 0 || deletePoint > mas.length-1) {
            return mas;
        }
        int[][] newMas = new int[mas.length - 1][];
        for (int i = 0; i < deletePoint; i++) {
            newMas[i] = mas[i];
        }
        for (int i = deletePoint+1; i < mas.length; i++) {
            newMas[i-1] = mas[i];
        }
        return newMas;
    }
}

