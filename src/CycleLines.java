import java.util.Scanner;

public class CycleLines {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int typeLine = scan.nextInt();
        int numberSymbols = scan.nextInt();
        char symbol = scan.next().charAt(0);
        if (typeLine < 0 | typeLine > 2 | numberSymbols < 0) {
            System.out.println("ERROR");
            }
        switch (typeLine) {
            case 1:
                while (numberSymbols > 0) {
                    System.out.println(symbol);
                    numberSymbols--;
                }
                break;
            case 2:
                while (numberSymbols > 0) {
                    System.out.print(symbol);
                    numberSymbols--;
                }
                break;

        }
    }
}
