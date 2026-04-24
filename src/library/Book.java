package library;

public class Book {
    private String title;
    private String author;
    private int year;

    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        this.year = year;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" - " + author + " (" + year + ")";
    }

    public String toFileFormat() {
        return title + "|" + author + "|" + year;
    }

    public static Book fromFileFormat(String line) {
        String[] parts = line.split("\\|");
        if (parts.length == 3) {
            return new Book(parts[0], parts[1], Integer.parseInt(parts[2]));
        }
        return null;
    }
}
