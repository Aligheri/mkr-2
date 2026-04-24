package palindrome;

import java.util.Scanner;

public class PalindromeChecker {

    public static boolean isPalindrome(String input) {
        if (input == null || input.isEmpty()) {
            return false;
        }

        String normalized = input.trim()
                                 .replaceAll("\\s+", "")
                                 .toLowerCase();

        String reversed = new StringBuilder(normalized).reverse().toString();

        return normalized.equals(reversed);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║        ПЕРЕВІРКА ПАЛІНДРОМІВ                           ║");
        System.out.println("║  Введіть слово або фразу для перевірки                 ║");
        System.out.println("║  Для виходу введіть 'exit'                             ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");
        System.out.println();

        while (true) {
            System.out.print("Введіть слово або фразу: ");
            String input = scanner.nextLine();

            if (input.trim().equalsIgnoreCase("exit")) {
                System.out.println("До побачення!");
                break;
            }

            if (isPalindrome(input)) {
                System.out.println("✓ \"" + input + "\" - є паліндромом");
            } else {
                System.out.println("✗ \"" + input + "\" - не є паліндромом");
            }
            System.out.println();
        }

        scanner.close();
    }
}
