package Array;

import java.util.Random;
import java.util.Scanner;

public class ExampleArray4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int[] arr = new int[a];
        int[] newarr = new int[a];
        int b = scan.nextInt();
        Random rand = new Random(b);
        int max = 0;
        int minus = 0;

        for(int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(-5, 16);
            int el = arr[i];
            newarr[i] = el;
            System.out.print(arr[i] + " ");
            if(arr[i] > arr[max]) max = i;
            if(arr[i] < 0) minus = i;
        }
        System.out.println();
        if(arr[minus] < 0) {
          newarr[max] = arr[minus];
          newarr[minus] = arr[max];
            for (int i = 0; i < newarr.length; i++) {
                System.out.print(newarr[i] + " ");
            }

        } else {
            for (int i = 0; i < newarr.length; i++) {
                System.out.print(newarr[i] + " ");
            }
        }
    }
}
