import java.util.Scanner;

public class Program24_AreaOfSquare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter side: ");
        double side = sc.nextDouble();

        System.out.println("Area = " + (side * side));
        sc.close();
    }
}
