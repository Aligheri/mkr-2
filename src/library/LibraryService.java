package library;

import java.util.List;

public interface LibraryService {

    void addBook(Book book);

    List<Book> findByAuthor(String author);

    boolean removeByTitle(String title);

    List<Book> getAllBooks();

    void saveToFile(String filename);

    void loadFromFile(String filename);
}
