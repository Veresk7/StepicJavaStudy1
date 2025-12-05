import java.util.Scanner;

public class TransferOfControl5 { //вычисление суммы минимальных делителей всех числе в заданном диапазоне
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int summa = 0;
        while (a <= b) {
            for(int i = 2; i <= a;) {
                int partial = a % i;
                if(partial == 0) {
                    summa = summa + i;
                    break;
                }
                i++;
            }
            a++;
        }
        System.out.println(summa);
    }
}
