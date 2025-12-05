import java.util.Scanner;

public class TransferOfControl {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        boolean flag = true;
        for(int i = 2; i < number;) {
           int partial = number % i;
           i++;
           if(partial == 0){
               flag = false;
               break;
           }
           }
        if(!flag | number == 1) {
               System.out.println("NO");
           } else {
            System.out.println("YES");
        }
    }
}
