package MassivsAndMethods;
import java.util.Random;
import java.util.Scanner;

public class MassivsAndMethods2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[] ar = new int[scan.nextInt()];
        long seed = scan.nextLong();
        init(ar, seed);
        print(ar);
        int[] b = reduceAfterMax(ar);
        print(b);
    }

    public static void init(int[] arr, long rnd) {
        Random fill = new Random(rnd);
        for (int i = 0; i < arr.length; i++) {
            arr[i] = fill.nextInt(-3, 6);
            }
    }

    public static void print(int[] arr) {
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
            }
        System.out.println();
    }

    public static int findMax(int[] arr) {
        int a = arr[0];
        int ind = 0;
        for (int i = 0; i < arr.length; i++) {
                if (a < arr[i]) {
                    a = arr[i];
                    ind = i;
                    }
        }
        return ind;
    }

    public static int[] reduceAfterMax(int[] aMas) {

        int[] bMas = new int[findMax(aMas) + 1];
        for(int i = 0; i < bMas.length; i++) {
            bMas[i] = aMas[i];
        }
        return bMas;
    }
}
