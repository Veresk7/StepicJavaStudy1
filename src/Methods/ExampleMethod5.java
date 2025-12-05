//Пользователь вводит ширину основания треугольника и символ, из которого треугольник и отрисовывается

package Methods;

import java.util.Scanner;

public class ExampleMethod5 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int baseNumber = scan.nextInt();
        String str = scan.next();
        char sim = str.charAt(0);
        printTriangle(baseNumber, sim);
    }
    static void printTriangle(int wheight, char simbol) {
        if(wheight % 2 != 0) { //проверка четности значения ширины: если ширина нечетная, то в строке нечетное тколичество символов
            for (int i = wheight; i >= 1; i = i - 2) {
                for (int j = i; j > 1; j = j - 2) {
                    System.out.print(" ");
                }
                for (int k = i; k <= wheight; k++) {
                    System.out.print(simbol);
                }
                System.out.println();
            }
        } else { //если ширина имеет нечетное значение, то в строке четное количество символов
          for (int i = wheight; i >= 1; i = i - 2) {
                for (int j = i; j > 2; j = j - 2) {
                    System.out.print(" ");
                }
                for (int k = i; k <= wheight+1; k++) {
                    System.out.print(simbol);
                }
                System.out.println();
            }
        }
    }
}
