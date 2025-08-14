package org.example;

public class Student {
    private String id;
    private String name;
    private int score;

    public Student(String id, String name, int score) {
        if (score < 0) throw new IllegalArgumentException("Score must be non-negative.");
        this.id = id;
        this.name = name;
        this.score = score;
    }


    public String getId() { return id; }
    public String getName() { return name; }
    public int getScore() { return score; }

    public void setScore(int score) {
        if (score < 0) throw new IllegalArgumentException("Score must be non-negative.");
        this.score = score;
    }

    @Override
    public String toString() {
        return name + " (ID: " + id + ") - Score: " + score;
    }
}
