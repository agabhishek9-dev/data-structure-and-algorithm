package dsa.arraydemo;
import java.util.Arrays;
import java.util.Comparator;

class Student {
    String name;
    int rollNo;

    Student(String name, int rollNo) {
        this.name = name;
        this.rollNo = rollNo;
    }

    // Overriding toString to print data neatly
    @Override
    public String toString() {
        return name + " (" + rollNo + ")";
    }
}

public class ArraySort {
    public static void main(String[] args) {
        Student[] students = {
                new Student("Alice", 103),
                new Student("Bob", 101),
                new Student("Charlie", 102)
        };

        // 1. Sort by Roll Number (Ascending) using Lambda
        Arrays.sort(students, (s1, s2) -> s1.rollNo - s2.rollNo);
        System.out.println("Sorted by Roll No: " + Arrays.toString(students));

        // 2. Sort by Name (Alphabetical) using Comparator.comparingInt
        Arrays.sort(students, Comparator.comparingInt(s -> s.rollNo));
        System.out.println("Sorted by Roll No: " + Arrays.toString(students));

        // 3. Sort by Name (Alphabetical) using Comparator.comparing
        Arrays.sort(students, Comparator.comparing(s -> s.name));
        System.out.println("Sorted by Name:    " + Arrays.toString(students));
    }
}

