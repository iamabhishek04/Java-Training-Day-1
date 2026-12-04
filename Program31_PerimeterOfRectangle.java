import java.util.Scanner;

public class Program31_PerimeterOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        System.out.println("Perimeter = " + (2 * (length + breadth)));
        sc.close();
    }
}
