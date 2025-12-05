import java.util.Scanner;

public class DoWhileDobleelitel {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int number1 = scan.nextInt();
        int divider=0;
        do {
            divider++;
            if (number % divider == 0) {
                if (number1 % divider == 0) {
                    System.out.println(divider + " ");
                }
            }
        } while (number / divider >= 1 & number1 / divider >= 1);
}
}
