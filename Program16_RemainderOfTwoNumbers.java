import java.util.Scanner;

public class Program16_RemainderOfTwoNumbers {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter two integers: ");
        int a = sc.nextInt();
        int b = sc.nextInt();

        if (b != 0) {
            System.out.println("Remainder = " + (a % b));
        } else {
            System.out.println("Cannot divide by zero.");
        }
        sc.close();
    }
}
