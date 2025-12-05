import java.util.Scanner;

public class MoneyCheck {


        public static void main(String[] args) {
            Scanner scan = new Scanner (System.in);
            int ruble = scan.nextInt();
            int penny = scan.nextInt();
            System.out.println((ruble+penny/100) + " р. " + (penny % 100) + " к.");
            // put your code here
        }
    }

