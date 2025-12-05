//Подсчет количества простых числе в диапазоне

package Methods;

import java.util.Scanner;

public class ExampleMethod2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int kol = simpleInRange(a, b);
        System.out.println(kol);
    }
    static int simpleInRange(int a, int b) {
        if(a > b) {
            int tmpNum = a;
            a = b;
            b = tmpNum;
        }
        int summ = 0;
        for(int i = a; i <= b;) {
            boolean flag = true;
            for(int j = 2; j < i;) {
                int partial = i % j;
                if (partial == 0) {
                    flag = false;
                    break;
                }
                j++;
            }
            if(i > 1 & flag) summ++;
            i++;
        }
        return summ; // put your code here
    }
}
