import java.util.Scanner;

public class Program15_QuotientOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two numbers: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();

        if (b != 0) {
            System.out.println("Quotient = " + (a / b));
        } else {
            System.out.println("Cannot divide by zero.");
        }
        sc.close();
    }
}
