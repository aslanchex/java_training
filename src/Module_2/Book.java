package Module_2;

import java.util.Comparator;
import java.util.Objects;
import java.util.SortedSet;
import java.util.TreeSet;

public class Book{
    private final String bookName;
    private final int bookYear;
    private final int bookSize;

    private static SortedSet<Book> sortedBooks = new TreeSet<Book>(
            Comparator.comparing(Book::getBookName)
    );

    public Book(String bookName, int bookYear, int bookSize) {
        if (bookYear < 0) {
            throw new IllegalArgumentException("Год выпуска не может быть отрицательным: " + ": " + bookName);
        }
        if (bookSize <= 0) {
            throw new IllegalArgumentException("Количество страниц должно быть больше 0: " + ": " + bookName);
        }

        this.bookName = bookName;
        this.bookYear = bookYear;
        this.bookSize = bookSize;

        sortedBooks.add(this);

    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Book book = (Book) o;
        return getBookYear() == book.getBookYear() && getBookSize() == book.getBookSize() && Objects.equals(getBookName(), book.getBookName());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getBookName(), getBookYear(), getBookSize());
    }

    public String getBookName() {
        return bookName;
    }

    @Override
    public String toString() {
        return bookName;
    }

// для проверки
//    public static List<Book> getBooksSortedByBooksize() {
//        return sortedBooks.stream().sorted(Comparator.comparingInt(Book::getBookSize)).toList();
//    }

    public int getBookSize() {
        return bookSize;
    }

    public int getBookYear() {
        return bookYear;
    }
}
