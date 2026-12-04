import java.util.Scanner;

public class Program05_PrintIntegerWithPlusSign {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int number = sc.nextInt();

        System.out.printf("%+d%n", number);
        sc.close();
    }
}
