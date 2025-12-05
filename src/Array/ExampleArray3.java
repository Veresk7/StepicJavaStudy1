package Array;

import java.util.Scanner;

public class ExampleArray3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int[] arr = new int[a];
        int min = 0;
        for(int i = 0; i < arr.length; i++) {
            arr[i] = scan.nextInt();
            }
        for(int i = 0; i < arr.length; i++) {
            if(arr[i] <= arr[min]) min = i;
            }
        arr[min] = -1;
        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
