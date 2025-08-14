package org.example;

import java.util.*;

public class StudentManager {
    private Map<String, Student> students;

    public StudentManager() {
        students = new HashMap<>();
    }

    public void addStudent(String id, String name, int score) throws Exception {
        if (students.containsKey(id)) {
            throw new Exception("Error: Student ID '" + id + "' already exists.");
        }
        students.put(id, new Student(id, name, score));
    }

    public void updateScore(String id, int newScore) throws Exception {
        Student student = students.get(id);
        if (student == null) {
            throw new Exception("Error: Student ID '" + id + "' not found.");
        }
        student.setScore(newScore);
    }

    public void deleteStudent(String id) throws Exception {
        if (!students.containsKey(id)) {
            throw new Exception("Error: Cannot delete. Student ID '" + id + "' not found.");
        }
        students.remove(id);
    }

    public Student getStudent(String id) throws Exception {
        Student student = students.get(id);
        if (student == null) {
            throw new Exception("Error: Student ID '" + id + "' not found.");
        }
        return student;
    }

    // Merge Sort
    public List<Student> rankStudentsMergeSort() {
        List<Student> ranked = new ArrayList<>(students.values());
        return mergeSort(ranked);
    }

    private List<Student> mergeSort(List<Student> list) {
        if (list.size() <= 1) return list;

        int mid = list.size() / 2;
        List<Student> left = mergeSort(list.subList(0, mid));
        List<Student> right = mergeSort(list.subList(mid, list.size()));

        return merge(left, right);
    }

    private List<Student> merge(List<Student> left, List<Student> right) {
        List<Student> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            if (left.get(i).getScore() >= right.get(j).getScore()) {
                result.add(left.get(i++));
            } else {
                result.add(right.get(j++));
            }
        }

        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));

        return result;
    }

    // Bubble Sort
    public List<Student> rankStudentsBubbleSort() {
        List<Student> ranked = new ArrayList<>(students.values());
        int n = ranked.size();

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;
            for (int j = 0; j < n - i - 1; j++) {
                if (ranked.get(j).getScore() < ranked.get(j + 1).getScore()) {
                    Collections.swap(ranked, j, j + 1);
                    swapped = true;
                }
            }
            if (!swapped) break;
        }

        return ranked;
    }
    public List<Student> binarySearchByScore(int targetScore) {
        List<Student> sortedList = rankStudentsMergeSort(); // Ensure list is sorted
        List<Student> result = new ArrayList<>();

        int left = 0;
        int right = sortedList.size() - 1;

        while (left <= right) {
            int mid = (left + right) / 2;
            int midScore = sortedList.get(mid).getScore();

            if (midScore == targetScore) {
                // Collect all students with the same score
                result.add(sortedList.get(mid));

                // Check left side
                int i = mid - 1;
                while (i >= 0 && sortedList.get(i).getScore() == targetScore) {
                    result.add(sortedList.get(i--));
                }

                // Check right side
                int j = mid + 1;
                while (j < sortedList.size() && sortedList.get(j).getScore() == targetScore) {
                    result.add(sortedList.get(j++));
                }

                break;
            } else if (midScore < targetScore) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return result;
    }
}
