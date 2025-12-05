import java.util.Scanner;

public class TransferOfControl2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int a = scan.nextInt();
        int b = scan.nextInt();
        for (int i = a; i <= b;) {
            boolean flag = true;
            for(int j = 2; j < i;) {
                int num = i % j;
                j++;
                if (num == 0) {
                    flag = false;
                    break;
                }
                }
            if(i !=1 & flag) System.out.print(i + " ");
            i++;
        }
    }
}

/*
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
*/