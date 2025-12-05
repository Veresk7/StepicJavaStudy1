//Выводит первое число диапазона с наибольшим количеством делителей
package Methods;

import java.util.Scanner;

public class ExampleMethod4 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int max = maxNumberDivider(a, b);
        System.out.println(max);
    }

    static int maxNumberDivider(int firstNumber, int secondNumber) {
        int maxDividerNum = 0;
        int maxDivider = 0;
        for(int i = firstNumber; i <= secondNumber;) {
            int newDivider = countDivider(i);
            if(newDivider > maxDivider) {
                maxDivider = newDivider;
                maxDividerNum = i;
            }
            i++;
        }
        return maxDividerNum;
    }


    static int countDivider(int a) {
        int count = 0;
        for(int i = 1; i <= a;) {
            int divider = a % i;
            if(divider == 0) {
                count++;
            }
            i++;
        }
        return count;
    }

    // put your code here

}
