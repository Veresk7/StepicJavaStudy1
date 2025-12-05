import java.util.Scanner;

public class CircleWhile2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        int check = a;
                if(a > b) {
            a = b;
            b = check;
        }
        int n = a;
        double result = a;
        while (n < b) {
            a++;
            result *= a;
            n++;
        }
        System.out.println("Diapason: " + a + "-"+ b);
        System.out.println(result);

    }
}
