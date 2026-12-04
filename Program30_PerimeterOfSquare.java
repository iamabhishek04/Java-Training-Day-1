import java.util.Scanner;

public class Program30_PerimeterOfSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double side = sc.nextDouble();

        System.out.println("Perimeter = " + (4 * side));
        sc.close();
    }
}
