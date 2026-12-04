import java.util.Scanner;

public class Program11_PrintAddressInMultipleLines {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your address: ");
        String address = sc.nextLine();

        System.out.println(address.replace(", ", "\\n"));
        sc.close();
    }
}
