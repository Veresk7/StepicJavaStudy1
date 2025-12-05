import java.util.Scanner;

class CodeAndMoney {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int number = scan.nextInt();
        int a = scan.nextInt();
        int b = scan.nextInt();
        int salary;
        int codeString;
        int panny;
        int delay;
        switch (number) {
            case 1 :
                panny = b / 3 * 20;
                codeString = (int)Math.ceil((double)(a + panny) / 50) * 100;
                System.out.println(codeString);
                break;
            case 2 :
                salary = a / 100 * 50;
                delay = (salary - b) /20 * 3+2;
                if(salary < b) {
                    System.out.println("ERROR");
                } else {
                    System.out.println(delay);
                } break;
            case 3 :
                salary = a / 100 * 50 - b/3*20;
                if (salary <= 0) {
                    System.out.println(0);
                } else {
                    System.out.println(salary);
                }
                break;
            default :
                System.out.println("ERROR");
        }

    }
}
