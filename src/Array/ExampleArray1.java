package Array;
import java.util.Scanner;
import java.util.Random;

public class ExampleArray1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int[] arr = new int[a];
        int b = scan.nextInt();
        Random rand = new Random(b);
        int sum = 0;
        double multiple = 1;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(-5, 6);
            System.out.print(arr[i] + " ");
            if (arr[i] > 0) {
                sum = sum + arr[i];
            }
            if (arr[i] < 0) {
                multiple = multiple * arr[i];
            }

        }
        System.out.println();
        System.out.println(sum + " " + multiple);
    }
}