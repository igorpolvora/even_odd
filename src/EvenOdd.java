import java.util.Locale;
import java.util.Scanner;

public class EvenOdd {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);


        System.out.println("Enter a number: ");
        int number;
        number = sc.nextInt();


        if (number %2 == 0) {
            System.out.println("Even");
        }
        else {
            System.out.println("Odd");
        }

        sc.close();
    }
}
