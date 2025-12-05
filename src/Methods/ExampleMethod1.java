//В случае если в диапазоне есть простое число, выводится True и False, если число не является простым

package Methods;

import java.util.Scanner;

public class ExampleMethod1 {
    public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            for (int i = 0; i < 5; i++) {
                int number = scan.nextInt();
                System.out.print(isPrime(number) + " ");
            }
        }

        static boolean isPrime(int a) {
            boolean flag = true;
            if (a < 2 ) flag = false;
            for(int i = 2; i < a;) {
                int partial = a % i;
                i++;
                if(partial == 0) {
                    flag = false;
                    break;
                }
            }
            return flag; // put your code here
        }
}
