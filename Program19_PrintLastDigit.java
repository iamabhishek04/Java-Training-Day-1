import java.util.Scanner;

public class Program19_PrintLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Last digit = " + (Math.abs(n) % 10));
        sc.close();
    }
}
