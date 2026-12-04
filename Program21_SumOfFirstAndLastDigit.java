import java.util.Scanner;

public class Program21_SumOfFirstAndLastDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int n = Math.abs(sc.nextInt());

        int last = n % 10;
        int first = n / 100;

        System.out.println("Sum = " + (first + last));
        sc.close();
    }
}
