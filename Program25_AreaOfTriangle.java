import java.util.Scanner;

public class Program25_AreaOfTriangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter base and height: ");
        double base = sc.nextDouble();
        double height = sc.nextDouble();

        System.out.println("Area = " + (0.5 * base * height));
        sc.close();
    }
}
