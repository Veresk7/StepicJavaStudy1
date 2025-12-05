import java.util.Scanner;

public class NestedLoop3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int height = scan.nextInt();
        if (height <= 0) {
            System.out.println("ERROR");
            return;
        }
        for (int i = 1; i <= height; i++) {
            for (int j = 1; j < i; j++){
                System.out.print(" ");
            }
            for(int k = height; k >=i; k-- ) {
                System.out.print("*");
            }
            System.out.println();

        }

    }
}