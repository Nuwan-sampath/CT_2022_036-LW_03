package Q10;
import java.util.Scanner;

public class Q10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter word/phrase: ");
        String input = sc.nextLine().replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(input).reverse().toString();

        if (input.equals(reversed)) System.out.println("It is a palindrome.");
        else System.out.println("Not a palindrome.");
    }
}