import java.util.Scanner;

public class NestedLoop2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int height = scan.nextInt();
        int wheight = scan.nextInt();
        if (height <= 0 || wheight <= 0) {
            System.out.println("ERROR");
            return;
        }
        for (int i = 1; i <= height; i++) {
            if (i == 1 | i == height) {
                for (int j = 1; j <= wheight; j++){
                    System.out.print("*");
                    }
                } else if ((i > 1) & (i < height)) {
                    System.out.print("*");
                    for (int k = 2; k < wheight; k++) {
                        System.out.print(" ");
                    }
                    System.out.print("*");

                }
            System.out.println();
        }

    }
}
