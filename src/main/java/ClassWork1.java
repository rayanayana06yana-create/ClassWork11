import java.util.*;
import java.util.stream.*;

class Student {
    String name;
    String group;
    double gpa;

    public Student(String name, String group, double gpa) {
        this.name = name;
        this.group = group;
        this.gpa = gpa;
    }

    @Override
    public String toString() {
        return name + " (" + group + ", GPA: " + gpa + ")";
    }
}

public class ClassWork1 {
    public static void main(String[] args) {

        // List of integers
        List<Integer> numbers = List.of(1, 2, 3, 4, 5, 6, 2, 4);

        // List of strings
        List<String> words = List.of("apple", "banana", "apricot", "orange");

        // List of students
        List<Student> students = List.of(
                new Student("Alice", "A1", 3.8),
                new Student("Bob", "A1", 3.2),
                new Student("Charlie", "B1", 3.9),
                new Student("David", "B1", 3.4),
                new Student("Emma", "A1", 3.7)
        );

        // 1. Filter even numbers
        List<Integer> evenNumbers = numbers.stream()
                .filter(n -> n % 2 == 0)
                .toList();
        System.out.println("Even numbers: " + evenNumbers);

        // 2. Convert strings to uppercase
        List<String> upperWords = words.stream()
                .map(String::toUpperCase)
                .toList();
        System.out.println("Uppercase words: " + upperWords);

        // 3. Count strings starting with 'a'
        long countA = words.stream()
                .filter(w -> w.startsWith("a"))
                .count();
        System.out.println("Words starting with 'a': " + countA);

        // 4. Sort numbers in descending order
        List<Integer> sortedDesc = numbers.stream()
                .sorted(Comparator.reverseOrder())
                .toList();
        System.out.println("Sorted descending: " + sortedDesc);

        // 5. Find max and min
        int max = numbers.stream().max(Integer::compare).get();
        int min = numbers.stream().min(Integer::compare).get();
        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

        // 6. Remove duplicates
        List<Integer> uniqueNumbers = numbers.stream()
                .distinct()
                .toList();
        System.out.println("Unique numbers: " + uniqueNumbers);

        // 7. Concatenate strings with commas
        String joined = String.join(",", words);
        System.out.println("Joined string: " + joined);

        // 8. Group students by group
        Map<String, List<Student>> groupedStudents = students.stream()
                .collect(Collectors.groupingBy(s -> s.group));

        System.out.println("Students grouped by group:");
        groupedStudents.forEach((group, list) -> {
            System.out.println(group + ": " + list);
        });

        // 9. Average GPA
        double averageGpa = students.stream()
                .mapToDouble(s -> s.gpa)
                .average()
                .orElse(0);

        System.out.println("Average GPA: " + averageGpa);

        // 10. First 3 students with GPA > 3.5
        List<Student> topStudents = students.stream()
                .filter(s -> s.gpa > 3.5)
                .limit(3)
                .toList();

        System.out.println("First 3 students with GPA > 3.5: " + topStudents);

        // 11. Count students with GPA > 3.5
        long highGpaCount = students.stream()
                .filter(s -> s.gpa > 3.5)
                .count();

        System.out.println("Number of students with GPA > 3.5: " + highGpaCount);
    }
}