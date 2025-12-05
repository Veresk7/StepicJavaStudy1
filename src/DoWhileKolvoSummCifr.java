import java.util.Scanner;

public class DoWhileKolvoSummCifr {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int count = 1;
        int summa = 0;
        do {
            summa = summa + Math.abs(number % 10);
            if (number / 10 > 0) count++;
            number = number / 10;
        } while (number != 0);
        System.out.println(count + " " + summa);

    }
}
