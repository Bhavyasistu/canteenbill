
import java.util.Scanner;

public class MyClass {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int a, b;
        double x, y;
        double unused = 100; // Unused variable

        System.out.print("Enter price of item 1: ");
        x = sc.nextDouble();

        System.out.print("Enter quantity of item 1: ");
        a = sc.nextInt();

        System.out.print("Enter price of item 2: ");
        y = sc.nextDouble();

        System.out.print("Enter quantity of item 2: ");
        b = sc.nextInt();

        double total = x * a;
        total = total + y * b;

        System.out.println("Item 1 total: " + (x * a));
        System.out.println("Item 2 total: " + (y * b));
        System.out.println("Total Bill: Rs. " + total);

        System.out.println("Thank you!");
        System.out.println("Thank you!");

        sc.close();
    }
}
