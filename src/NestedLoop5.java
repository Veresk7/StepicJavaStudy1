import java.util.Scanner;

public class NestedLoop5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        for (int i = 1; i <= number; i++) {
            for(int k = 1; k <=number; k++ ) {
                System.out.print(i*k + "\t");
            }
            System.out.println();

        }

    }
}
