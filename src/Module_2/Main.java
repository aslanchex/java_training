package Module_2;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Comparator;
import java.util.stream.Stream;

public class Main {
    public static void main(String[] args) {
        try (Stream<String> lines = Files.lines(Path.of("BooksOnHandWithoutException.txt"))){
            StudentRepository.parseStudents(lines)
                    .stream()
                    .peek(System.out::println)
                    .flatMap( student -> student.getBooks().stream())
                    .distinct()
                    .sorted(Comparator.comparingInt(Book::getBookSize))
                    .filter(book -> book.getBookYear() > 2000)
                    .limit(3)
                    .map(Book::getBookYear)
                    .findFirst()
                    .ifPresentOrElse(
                            year -> System.out.println("Год: " + year),
                            () -> System.out.println("Книги не найдены"));

        } catch (IOException e) {
           return;
        }
    }
}
