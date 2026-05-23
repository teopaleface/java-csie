import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsApp {
    public static void main(String[] args) {
        studentNames();
        sumOfIntegers();
        reverseList();
        uniqueWordsCounter();
        wordFrequencyCounter();
        phoneBook();
        studentsManagementSystem();
        sortStudents();
        removeDuplicateStudents();
        lruCache();
        mergeTwoMaps();
    }

    public static void studentNames() {
        System.out.println("1. Student names");

        ArrayList<String> names = new ArrayList<>();
        names.add("Ana");
        names.add("Maria");
        names.add("Ion");
        names.add("Andrei");
        names.add("Elena");

        System.out.println(names);
        names.remove(2);
        System.out.println(names);
    }

    public static void sumOfIntegers() {
        System.out.println("2. Sum of integers");

        List<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 4, 7, 10, 3, 8, 2, 9, 1, 6, 5);

        int sum = 0;
        for (Integer number : numbers) {
            sum += number;
        }

        double average = (double) sum / numbers.size();
        System.out.println("sum = " + sum);
        System.out.println("average = " + average);
    }

    public static void reverseList() {
        System.out.println("3. Reverse list");

        List<Integer> numbers = new ArrayList<>();
        Collections.addAll(numbers, 1, 2, 3, 4, 5, 6);

        for (int i = 0; i < numbers.size() / 2; i++) {
            int oppositeIndex = numbers.size() - 1 - i;
            Integer aux = numbers.get(i);
            numbers.set(i, numbers.get(oppositeIndex));
            numbers.set(oppositeIndex, aux);
        }

        System.out.println(numbers);
    }

    public static void uniqueWordsCounter() {
        System.out.println("4. Unique words counter");

        String sentence = "java is fun and java is useful";
        String[] words = sentence.split(" ");
        Set<String> uniqueWords = new HashSet<>();

        for (String word : words) {
            uniqueWords.add(word);
        }

        System.out.println(uniqueWords);
        System.out.println("count = " + uniqueWords.size());
    }

    public static void wordFrequencyCounter() {
        System.out.println("5. Word frequency counter");

        String input = "apple banana apple orange banana apple";
        String[] words = input.split(" ");
        Map<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            if (frequency.containsKey(word)) {
                frequency.put(word, frequency.get(word) + 1);
            } else {
                frequency.put(word, 1);
            }
        }

        System.out.println(frequency);
    }

    public static void phoneBook() {
        System.out.println("6. Phone book");

        Map<String, String> phoneBook = new HashMap<>();
        phoneBook.put("Ana", "0711111111");
        phoneBook.put("Maria", "0722222222");
        phoneBook.put("Ion", "0733333333");

        String searchedName = "Maria";
        System.out.println(searchedName + " -> " + phoneBook.get(searchedName));

        for (Map.Entry<String, String> entry : phoneBook.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    public static void studentsManagementSystem() {
        System.out.println("7. Students management system");

        List<Student> students = createStudents();

        for (Student student : students) {
            System.out.println(student);
        }

        Student bestStudent = students.get(0);
        for (Student student : students) {
            if (student.getGrade() > bestStudent.getGrade()) {
                bestStudent = student;
            }
        }

        System.out.println("highest grade = " + bestStudent);
    }

    public static void sortStudents() {
        System.out.println("8. Sort students");

        List<Student> studentsByName = createStudents();
        studentsByName.sort(Comparator.comparing(Student::getName));
        System.out.println(studentsByName);

        List<Student> studentsByGrade = createStudents();
        studentsByGrade.sort(Comparator.comparing(Student::getGrade).reversed());
        System.out.println(studentsByGrade);
    }

    public static void removeDuplicateStudents() {
        System.out.println("9. Remove duplicates");

        List<Student> students = new ArrayList<>();
        students.add(new Student("Ana", 10));
        students.add(new Student("Maria", 8));
        students.add(new Student("Ana", 10));
        students.add(new Student("Ion", 7));
        students.add(new Student("Maria", 8));

        Set<Student> uniqueStudents = new HashSet<>(students);
        List<Student> result = new ArrayList<>(uniqueStudents);

        System.out.println(result);
    }

    public static void lruCache() {
        System.out.println("10. LRU cache");

        SimpleLruCache cache = new SimpleLruCache(3);
        cache.put("one", 1);
        cache.put("two", 2);
        cache.put("three", 3);
        cache.get("one");
        cache.put("four", 4);
        cache.printCache();
    }

    public static void mergeTwoMaps() {
        System.out.println("11. Merge two maps");

        Map<String, Integer> firstMap = new LinkedHashMap<>();
        firstMap.put("apple", 2);
        firstMap.put("banana", 3);
        firstMap.put("orange", 1);

        Map<String, Integer> secondMap = new LinkedHashMap<>();
        secondMap.put("apple", 5);
        secondMap.put("kiwi", 4);
        secondMap.put("banana", 1);

        Map<String, Integer> result = new LinkedHashMap<>();

        for (Map.Entry<String, Integer> entry : firstMap.entrySet()) {
            result.put(entry.getKey(), entry.getValue());
        }

        for (Map.Entry<String, Integer> entry : secondMap.entrySet()) {
            if (result.containsKey(entry.getKey())) {
                result.put(entry.getKey(), result.get(entry.getKey()) + entry.getValue());
            } else {
                result.put(entry.getKey(), entry.getValue());
            }
        }

        System.out.println(result);
    }

    public static List<Student> createStudents() {
        List<Student> students = new ArrayList<>();
        students.add(new Student("Ana", 10));
        students.add(new Student("Maria", 8));
        students.add(new Student("Ion", 7));
        students.add(new Student("Andrei", 9));
        students.add(new Student("Elena", 6));
        return students;
    }
}
