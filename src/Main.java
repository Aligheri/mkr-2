import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println();
            System.out.println("╔══════════════════════════════════════════════════════════╗");
            System.out.println("║              МОДУЛЬНА КОНТРОЛЬНА РОБОТА №2               ║");
            System.out.println("╠══════════════════════════════════════════════════════════╣");
            System.out.println("║  Виберіть програму для запуску:                          ║");
            System.out.println("║                                                          ║");
            System.out.println("║  1. Перевірка паліндромів (Завдання 12)                  ║");
            System.out.println("║  2. Бібліотека (Завдання 13)                             ║");
            System.out.println("║  3. Анімований квадрат (Завдання 14)                     ║");
            System.out.println("║  0. Вихід                                                ║");
            System.out.println("╚══════════════════════════════════════════════════════════╝");
            System.out.print("Ваш вибір: ");

            String input = scanner.nextLine().trim();

            switch (input) {
                case "1":
                    System.out.println("\n--- Запуск: Перевірка паліндромів ---\n");
                    palindrome.PalindromeChecker.main(args);
                    break;
                case "2":
                    System.out.println("\n--- Запуск: Бібліотека ---\n");
                    library.LibraryMain.main(args);
                    break;
                case "3":
                    System.out.println("\n--- Запуск: Анімований квадрат ---\n");
                    animated.AnimatedMain.main(args);
                    break;
                case "0":
                    System.out.println("До побачення!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
        }
    }
}
