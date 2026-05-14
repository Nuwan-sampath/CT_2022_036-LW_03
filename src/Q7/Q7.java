package Q7;
import java.util.Scanner;

public class Q7{
    public static int countDigits(int n) {
        return String.valueOf(Math.abs(n)).length();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("Enter integer (negative to stop): ");
            int num = sc.nextInt();
            if (num < 0)
                break;
            System.out.println("Digits: " + countDigits(num));
        }
    }
}