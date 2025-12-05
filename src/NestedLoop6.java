import java.util.Scanner;

public class NestedLoop6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int check = a;
        int max1 = 0;
        int number = 0;
        if(a > b) {
            a = b;
            b = check;
        }
        for(int i = a; i <= b; i = i + 1) {
            int k = Math.abs(i);
            int max2 = 0;
            for(int j = k*10; j > 0; j = j / 10) {
                int z = j;
                max2 = max2 + z % 10;
            }
            if(max2 > max1) {
                max1 = max2;
                number = i;
            }
        }
        System.out.println(number);
    }
}
