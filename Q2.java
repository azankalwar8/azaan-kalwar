import java.util.Scanner;

public class Q2 {
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        double area = (22/7) * r * r;
        double circumference = 2 * (22/7)* r;

        System.out.println("Area = " + area);
        System.out.println("Circumference = " + circumference);
    }
}
