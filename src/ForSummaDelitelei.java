import java.util.Scanner;

public class ForSummaDelitelei {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int summa = 0;
        int divider = 1;
        for (int i = 0; i < number; i++) {
            summa = number % divider == 0 ? summa + divider : summa;
            divider++;
        }
        System.out.println(summa);
        scan.close();
    }
}
