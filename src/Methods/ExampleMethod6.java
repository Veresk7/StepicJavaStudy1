//Перегрузка методов. Вычисление площади квадрата или треугольника в зависимости от количества введенных значений

package Methods;

import java.util.Scanner;

public class ExampleMethod6 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int figure = scan.nextInt();
        if(figure == 1) {
            double a = scan.nextDouble();
            square(a);
        } else if (figure == 2) {
            double a = scan.nextDouble();
            double b = scan.nextDouble();
            square(a, b);
        }
    }

    public static void square(double a) {
        double countSquare = Math.pow(a, 2);
        System.out.printf("%.2f", countSquare);
    }

    public static void square(double a, double b) {
        double countSquare = (a * b);
        System.out.printf("%.2f", countSquare);
    }
}
