import java.util.Scanner;

public class Program08_PrintMarksInFiveSubjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks for subject 1: ");
        int m1 = sc.nextInt();
        System.out.print("Enter marks for subject 2: ");
        int m2 = sc.nextInt();
        System.out.print("Enter marks for subject 3: ");
        int m3 = sc.nextInt();
        System.out.print("Enter marks for subject 4: ");
        int m4 = sc.nextInt();
        System.out.print("Enter marks for subject 5: ");
        int m5 = sc.nextInt();

        System.out.println(m1);
        System.out.println(m2);
        System.out.println(m3);
        System.out.println(m4);
        System.out.println(m5);
        sc.close();
    }
}
