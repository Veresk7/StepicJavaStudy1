import java.util.Scanner;

public class TransferOfControl3 {
    public static void main(String[] args) {
            Scanner scan = new Scanner(System.in);
            int a = scan.nextInt();
            int b = scan.nextInt();
            int c = a;
            boolean flag = false;
            if(a>b) {
                a = b;
                b = c;
            }
            for (int i = a; i <= b;) {
                                for(int j = 2; j < i;) {
                    int num = i % j;
                    j++;
                    if (num == 0) {
                        flag = true;
                        break;
                    }
                }
                if(i != 1 & flag) {
                    System.out.print(i + " ");
                    return;
                }
                i++;
            }
            if(flag == false) System.out.println("NO");
        }
    }

