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

    }
}
