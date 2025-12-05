// Код выводит в консоль все делители натурального числа
package Methods;

import java.util.Scanner;

public class ExampleMethod3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        printDivider(number);
    }

    static void printDivider(int a) {
        for(int i = 1; i <= a;) {
            int divider = a % i;
            if(divider == 0) {
                System.out.print(i + " ");
            }
            i++;
        }
    }
}
