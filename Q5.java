import java.util.Scanner;

 public class Q5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter voltage: ");
        double voltage = sc.nextDouble();

        System.out.print("Enter current (ampere): ");
        double current = sc.nextDouble();

        double watts = voltage * current;

        System.out.println("Power (Watts) = " + watts);
    }
}
