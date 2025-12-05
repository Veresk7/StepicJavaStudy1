import java.util.Scanner;

public class DoWhileCountDelitel {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int controlNumber = scan.nextInt();
        int delitel;
        int count = 0;
        do {
            delitel = scan.nextInt();
            if (controlNumber % delitel == 0 &delitel > 0) {
                count++;
            }
            } while (delitel > 0);
        System.out.println(count);
    }
}
