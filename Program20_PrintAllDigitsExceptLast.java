import java.util.Scanner;

public class Program20_PrintAllDigitsExceptLast {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int n = sc.nextInt();

        System.out.println("Number without last digit = " + (n / 10));
        sc.close();
    }
}
