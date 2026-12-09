package Module_2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.stream.Stream;

public class StudentRepository {
    private static ArrayList<Student> students =  new ArrayList<Student>();
    private static int counterId;

    public static ArrayList<Student> parseStudents(Stream<String> lines) {
        lines.forEach( x -> {
                    students.add( new Student(
                            x.split(":")[0].split(" ")[0].toString(),
                            x.split(":")[0].split(" ")[1].toString(),
                            Arrays.stream(x.split(":")[1].split(";"))
                                    .map( s -> s.split(","))
                                    .map( p -> new Book(p[0].trim(),
                                            Integer.parseInt(p[1].trim()),
                                            Integer.parseInt(p[2].trim())))
                                    .toList()));
                }
        );

//        students.forEach( x -> System.out.println(x.toString()));

        return students;
    }

    public static ArrayList<Student> peek() {
        return students;
    }

    public static int getCounterId() {
        return counterId;
    }

    public static int getIncrementCounterId() {
        ++StudentRepository.counterId;

        return StudentRepository.counterId;
    }
}
