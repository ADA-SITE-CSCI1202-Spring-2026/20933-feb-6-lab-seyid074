import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        
        int n1 = s.nextInt();
        int n2 = s.nextInt();

        System.out.println("Sum: " + (n1 + n2));
        System.out.println("Subtraction: " + (n1 - n2));
        System.out.println("Multiplication: " + (n1 * n2));
        System.out.println("Integer Division: " + (n1 / n2));
        System.out.println("Remainder: " + (n1 % n2));
        
        s.close();
    }
}
