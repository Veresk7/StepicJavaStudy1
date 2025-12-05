import java.util.Scanner;

public class NestedLoop4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int wheight = scan.nextInt();
        if (wheight <= 0) {
            System.out.println("ERROR");
            return;
        }
        for (int i = 1; i <= wheight; i=i+2) {
            for (int j = 1; j < i; j=j+2){
                System.out.print(" ");
            }
            for(int k = wheight; k >=i; k-- ) {
                System.out.print("*");
            }
            System.out.println();

        }

    }
}