import java.util.Scanner;

public class TransferOfControl4 { //поиск суммы всех четных делдиттелей вводимого числа
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int delitel = 0;
        int summa = 0;
        while (delitel < number) {
            delitel++;
            if (delitel == number) break;
            int partial = number % delitel;
            if (partial != 0 | (delitel % 2) != 0 | delitel ==1) continue;
            summa = summa + delitel;
        }
        System.out.println(summa);
    }
}
