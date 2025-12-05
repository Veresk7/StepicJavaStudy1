package Arrays_4;

import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Arrays1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int randomStart = scan.nextInt();
        int control = scan.nextInt();
        int[] arr = new int[a];
        Random rand = new Random(randomStart);
        for(int i = 0; i < arr.length; i++) {
            arr[i] = rand.nextInt(2, 16);
        }
        Arrays.sort(arr);
        String str = Arrays.toString(arr);
        System.out.println(str);
        int ind = Arrays.binarySearch(arr, control);
        if(ind < 0) {
            System.out.println("ERROR");
        } else {
            int[] newArr = Arrays.copyOfRange(arr, 0, ind+1);
            String newStr = Arrays.toString(newArr);
            System.out.println(newStr);
        }

    }
}
