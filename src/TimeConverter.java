import java.util.Scanner;

public class TimeConverter {
        public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            int second = scan.nextInt();
            int hour = second / 3600;
            second = second % 3600;
            int minute = second / 60;
            second = second % 60;
            System.out.println(hour + " часов " + minute + " минут " + second + " секунд");
            scan.close();
            // put your code here
        }
    }
