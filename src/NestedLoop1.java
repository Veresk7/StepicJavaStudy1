import java.util.Scanner;

public class NestedLoop1 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int height = scan.nextInt();
        for(int i = height; i >= 1; i--) {
           for(int j = i; j >=1; j--) {
               System.out.print(i);
           }
            System.out.println();
        }
    }
}
