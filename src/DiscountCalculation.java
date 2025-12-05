import java.util.Scanner;

class DiscountCalculation {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            int rub = scan.nextInt();
            int kop  = scan.nextInt();
            int discount = scan.nextInt();
            int price = rub*100+kop;
            int newPrice = price - price * discount / 100;
            rub = newPrice / 100;
            kop = newPrice % 100;
            System.out.printf("%02d руб. %02d коп.", rub, kop);
            // put your code here
        }
    }

