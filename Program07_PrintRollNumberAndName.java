import java.util.Scanner;

public class Program07_PrintRollNumberAndName {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter roll number: ");
        int rollNo = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.println("Roll No: " + rollNo + ", Name: " + name);
        sc.close();
    }
}
