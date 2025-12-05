import java.util.Scanner;

public class ForSerchMin {
    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);
        int n = scan.nextInt();
        int min = scan.nextInt();
        for (int i = 1; i < n; i++) {
            int number = scan.nextInt();
            min = number < min ? number : min;
        }
        System.out.println(min);
        scan.close();
    }
}
