package org.example;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        StudentManager manager = new StudentManager();
        System.out.println("Running Sorting Tests...\n");

        try {
            manager.addStudent("S001", "Alice", 88);
            manager.addStudent("S002", "Bob", 95);
            manager.addStudent("S003", "Charlie", 72);
            manager.addStudent("S004", "Diana", 95);
            manager.addStudent("S005", "Eve", 85);
            manager.addStudent("S006", "Fima", 83);
            manager.addStudent("S007", "George", 76);
            manager.addStudent("S008", "Henry", 90);
            manager.addStudent("S009", "Ian", 87);
            manager.addStudent("S010", "Kay", 79);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Test 2: Add Duplicate ID
        try {
            manager.addStudent("S002", "Eve", 90);
        } catch (Exception e) {
            System.out.println("Test 2 Passed: " + e.getMessage());
        }

        // Test 3: Update Score
        try {
            manager.updateScore("S003", 85);
            System.out.println("Test 3 Passed: Score updated for Charlie.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Test 4: Update Non-existent Student
        try {
            manager.updateScore("S999", 80);
        } catch (Exception e) {
            System.out.println("Test 4 Passed: " + e.getMessage());
        }

        // Test 5: Delete Student
        try {
            manager.deleteStudent("S001");
            System.out.println("Test 5 Passed: Alice deleted.");
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Test 6: Delete Non-existent Student
        try {
            manager.deleteStudent("S001");
        } catch (Exception e) {
            System.out.println("Test 6 Passed: " + e.getMessage());
        }

        // Test 7: Retrieve Student
        try {
            Student s = manager.getStudent("S002");
            System.out.println("Test 7 Passed: Retrieved - " + s);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        // Test 8: Retrieve Non-existent Student
        try {
            manager.getStudent("S999");
        } catch (Exception e) {
            System.out.println("Test 8 Passed: " + e.getMessage());
        }

        // Merge Sort Ranking
        System.out.println("Rankings with Merge Sort:");
        for (Student s : manager.rankStudentsMergeSort()) {
            System.out.println(s);

            long startTime = System.nanoTime(); // Start timer

            List<Student> rankedMerge = manager.rankStudentsMergeSort(); // Run sorting

            long endTime = System.nanoTime(); // End timer
            long duration = endTime - startTime;

            System.out.println("Merge Sort took: " + duration + " nanoseconds");
        }


        // Bubble Sort Ranking
        System.out.println("\nRankings with Bubble Sort:");
        for (Student s : manager.rankStudentsBubbleSort()) {
            System.out.println(s);

            long startTime = System.nanoTime(); // Start timer

            List<Student> rankedMerge = manager.rankStudentsMergeSort(); // Run sorting

            long endTime = System.nanoTime(); // End timer
            long duration = endTime - startTime;

            System.out.println("Merge Sort took: " + duration + " nanoseconds");


        }
        System.out.println("\nSearching for students with score = 87:");
        List<Student> found = manager.binarySearchByScore(87);
        if (found.isEmpty()) {
            System.out.println("No students found with that score.");
        } else {
            for (Student s : found) {
                System.out.println(s);
            }
        }

        int runs = 10;
        long totalTime = 0;

        for (int i = 0; i < runs; i++) {
            long start = System.nanoTime();
            manager.rankStudentsMergeSort();
            long end = System.nanoTime();
            totalTime += (end - start);
        }
        System.out.println("\nAverage Merge Sort time: " + (totalTime / runs / 1_000_000.0) + " ms");

        for (int i = 0; i < runs; i++) {
            long start = System.nanoTime();
            manager.rankStudentsBubbleSort();
            long end = System.nanoTime();
            totalTime += (end - start);
        }

        System.out.println("\nAverage Bubble Sort time: " + (totalTime / runs / 1_000_000.0) + " ms");

    }
}