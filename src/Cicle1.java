import java.util.Scanner;

public class Cicle1 {
       static final int N = 10;

        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            int kol = 0;
            int badMark = 0;
            int mark;
            while (kol < N) {
                mark = scan.nextInt();
                if(mark < 4) {
                    badMark += 1;
                } else {
                    badMark += 0;
                }
                kol++;
            }

            System.out.println(badMark);





            // put your code here
        }

}