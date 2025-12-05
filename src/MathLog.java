import java.util.Locale;
import java.util.Scanner;

public class MathLog {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US); //Подключение возможности разделять дробные значения точкой, а не запятой
        Scanner scan = new Scanner(System.in);
        double x = scan.nextDouble();
        double y = Math.log(x + 7 *Math.sqrt(Math.pow(x, 4) +Math.PI));
        System.out.printf("%.4f", y);
        scan.close();

        // put your code here
    }
}
