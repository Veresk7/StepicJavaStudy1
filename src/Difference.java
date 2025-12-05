import java.util.Scanner; //подключение объекта класса Scanner из библиотеки java.util, необходимого для работы с потоком ввода с клавиатуры
public class Difference {
            public static void main(String[] args) {
            Scanner scan = new Scanner(System.in); // объект Scanner создается перед присвоением знанчения переменным
            int salary1 = scan.nextInt();
            int salary2 = scan.nextInt();
            int salary3 = scan.nextInt();

            int max = salary1 > salary2 ? salary1 : salary2; //тернарная операция
            max = max > salary3 ? max : salary3;
            int min = salary1 < salary2 ? salary1 : salary2;
            min = min < salary3 ? min : salary3;

            System.out.println(max - min);
                scan.close(); //закрытиее потока ввода с клавиатуры
            // put your code here
        }
    }

