import java.util.Scanner;

public class scan1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter byte value: ");
        byte a = sc.nextByte();
        System.out.println("Byte value is: " + a);

        System.out.println("Enter short value: ");
        short b = sc.nextShort();
        System.out.println("Short value is: " + b);

        System.out.println("Enter int value: ");
        int c = sc.nextInt();
        System.out.println("Integer value is: " + c);

        System.out.println("Enter the Float value: ");
        Float d = sc.nextFloat();
        System.out.println("Float value: " + d);

        System.out.println("Enter the Double value: ");
        double e = sc.nextDouble();
        System.out.println("Double value: " + e);

        System.out.println("Enter the Boolean value: ");
        boolean f = sc.nextBoolean();
        System.out.println("Boolean value: " + f);

        System.out.println("Enter the String value: ");
        String g = sc.next();
        System.out.println("String value: " + g);

    }
}
