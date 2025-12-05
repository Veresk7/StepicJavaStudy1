//import java.util.Locale;
import java.util.Scanner;

public class Func {
        public static void main(String[] args) {
            //Locale.setDefault(Locale.US);
            Scanner scan = new Scanner(System.in);
            double a = scan.nextDouble();
            //double z1= Math.sin(3 * Math.PI - 2 * a);
            double z = 2 * Math.pow(Math.sin(3 * Math.PI - 2 * a), 2)*Math.pow(Math.cos(5 * Math.PI + 2 * a), 2);
            double y = (1/4) - (Math.sin((double)5 * Math.PI / 2 -(double) 8 * a)/4);
            System.out.printf("%.5f %.5f", y, z);
            scan.close();
        }
    }
