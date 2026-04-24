package library;

import java.util.List;
import java.util.Scanner;

public class LibraryMain {

    private static final String DEFAULT_FILE = "books.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        LibraryService library = new LibraryServiceImpl();

        System.out.println("╔════════════════════════════════════════════════════════╗");
        System.out.println("║                    БІБЛІОТЕКА                          ║");
        System.out.println("╚════════════════════════════════════════════════════════╝");

        boolean running = true;

        while (running) {
            printMenu();
            System.out.print("Виберіть опцію: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Невірний вибір. Спробуйте ще раз.\n");
                continue;
            }

            System.out.println();

            switch (choice) {
                case 1:
                    addBook(scanner, library);
                    break;
                case 2:
                    findByAuthor(scanner, library);
                    break;
                case 3:
                    removeByTitle(scanner, library);
                    break;
                case 4:
                    showAllBooks(library);
                    break;
                case 5:
                    saveToFile(scanner, library);
                    break;
                case 6:
                    loadFromFile(scanner, library);
                    break;
                case 0:
                    System.out.println("До побачення!");
                    running = false;
                    break;
                default:
                    System.out.println("Невірний вибір. Спробуйте ще раз.");
            }
            System.out.println();
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("┌────────────────────────────────────┐");
        System.out.println("│  1. Додати книгу                   │");
        System.out.println("│  2. Знайти за автором              │");
        System.out.println("│  3. Видалити за назвою             │");
        System.out.println("│  4. Показати всі книги             │");
        System.out.println("│  5. Зберегти у файл                │");
        System.out.println("│  6. Завантажити з файлу            │");
        System.out.println("│  0. Вихід                          │");
        System.out.println("└────────────────────────────────────┘");
    }

    private static void addBook(Scanner scanner, LibraryService library) {
        System.out.println("--- Додавання книги ---");

        System.out.print("Введіть назву книги: ");
        String title = scanner.nextLine().trim();

        System.out.print("Введіть автора: ");
        String author = scanner.nextLine().trim();

        System.out.print("Введіть рік видання: ");
        int year;
        try {
            year = Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            System.out.println("Невірний формат року. Книгу не додано.");
            return;
        }

        Book book = new Book(title, author, year);
        library.addBook(book);
        System.out.println("✓ Книгу додано: " + book);
    }

    private static void findByAuthor(Scanner scanner, LibraryService library) {
        System.out.println("--- Пошук за автором ---");

        System.out.print("Введіть ім'я автора: ");
        String author = scanner.nextLine().trim();

        List<Book> found = library.findByAuthor(author);

        if (found.isEmpty()) {
            System.out.println("Книги автора \"" + author + "\" не знайдено.");
        } else {
            System.out.println("Знайдено книг: " + found.size());
            for (int i = 0; i < found.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + found.get(i));
            }
        }
    }

    private static void removeByTitle(Scanner scanner, LibraryService library) {
        System.out.println("--- Видалення книги ---");

        System.out.print("Введіть назву книги для видалення: ");
        String title = scanner.nextLine().trim();

        if (library.removeByTitle(title)) {
            System.out.println("✓ Книгу \"" + title + "\" видалено.");
        } else {
            System.out.println("✗ Книгу \"" + title + "\" не знайдено.");
        }
    }

    private static void showAllBooks(LibraryService library) {
        System.out.println("--- Усі книги в бібліотеці ---");

        List<Book> allBooks = library.getAllBooks();

        if (allBooks.isEmpty()) {
            System.out.println("Бібліотека порожня.");
        } else {
            System.out.println("Всього книг: " + allBooks.size());
            for (int i = 0; i < allBooks.size(); i++) {
                System.out.println("  " + (i + 1) + ". " + allBooks.get(i));
            }
        }
    }

    private static void saveToFile(Scanner scanner, LibraryService library) {
        System.out.println("--- Збереження у файл ---");

        System.out.print("Введіть ім'я файлу (або Enter для '" + DEFAULT_FILE + "'): ");
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            filename = DEFAULT_FILE;
        }

        library.saveToFile(filename);
    }

    private static void loadFromFile(Scanner scanner, LibraryService library) {
        System.out.println("--- Завантаження з файлу ---");

        System.out.print("Введіть ім'я файлу (або Enter для '" + DEFAULT_FILE + "'): ");
        String filename = scanner.nextLine().trim();

        if (filename.isEmpty()) {
            filename = DEFAULT_FILE;
        }

        library.loadFromFile(filename);
    }
}
