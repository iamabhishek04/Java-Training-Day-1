import java.util.Scanner;

public class Program23_AreaOfRectangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter length and breadth: ");
        double length = sc.nextDouble();
        double breadth = sc.nextDouble();

        System.out.println("Area = " + (length * breadth));
        sc.close();
    }
}
