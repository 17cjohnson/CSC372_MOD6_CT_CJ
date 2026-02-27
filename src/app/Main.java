package app;

import java.util.ArrayList;
import java.util.Comparator;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<Student>();

        students.add(new Student(1, "Christian Johnson", "San Diego"));
        students.add(new Student(2, "John Doe", "Los Angeles"));
        students.add(new Student(3, "Peter Piper", "Irvine"));
        students.add(new Student(4, "Johnny Appleseed", "Anaheim"));
        students.add(new Student(5, "Michael Jackson", "Long Beach"));
        students.add(new Student(6, "Harry Potter", "Santa Ana"));
        students.add(new Student(7, "John Snow", "Riverside"));
        students.add(new Student(8, "Rob Stark", "Oceanside"));
        students.add(new Student(9, "Tryian Lannister", "Escondido"));
        students.add(new Student(10, "Spongebob Squarepants", "Chula Vista"));
        students.add(new Student(11, "Patrick Star", "San Bernandino"));

        System.out.println("Original List:");
        printList(students);

        ArrayList<Student> sortedByName =
                sortStudents(students, new SortByName());

        System.out.println("\nSorted Alphabetically By Name:");
        printList(sortedByName);

        ArrayList<Student> sortedByRollno =
                sortStudents(students, new SortByRollno());

        System.out.println("\nSorted Numerically By Roll Number:");
        printList(sortedByRollno);
    }

    public static void selectionSort(ArrayList<Student> list, Comparator<Student> comparator) {

        for (int i = 0; i < list.size() - 1; i++) {

            int minIndex = i;

            for (int j = i + 1; j < list.size(); j++) {
                if (comparator.compare(list.get(j), list.get(minIndex)) < 0) {
                    minIndex = j;
                }
            }

            Student temp = list.get(i);
            list.set(i, list.get(minIndex));
            list.set(minIndex, temp);
        }
    }

    // (new method)
    public static ArrayList<Student> sortStudents(
            ArrayList<Student> original,
            Comparator<Student> comparator) {

        ArrayList<Student> copy = new ArrayList<Student>(original);
        selectionSort(copy, comparator);
        return copy;
    }

    public static void printList(ArrayList<Student> list) {
        for (int i = 0; i < list.size(); i++) {
            System.out.println(list.get(i));
        }
    }
}