package com.academiadev.model;

import java.util.Objects;

public class Course {
    private final String title; // único
    private String description;
    private String instructorName;
    private int durationInHours;
    private DifficultyLevel difficultyLevel;
    private Status status;

    public Course(String title, String description, String instructorName,
                  int durationInHours, DifficultyLevel difficultyLevel, Status status) {
        this.title = Objects.requireNonNull(title);
        this.description = description;
        this.instructorName = instructorName;
        this.durationInHours = durationInHours;
        this.difficultyLevel = difficultyLevel;
        this.status = status;
    }

    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }
    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
    public int getDurationInHours() { return durationInHours; }
    public void setDurationInHours(int durationInHours) { this.durationInHours = durationInHours; }
    public DifficultyLevel getDifficultyLevel() { return difficultyLevel; }
    public void setDifficultyLevel(DifficultyLevel difficultyLevel) { this.difficultyLevel = difficultyLevel; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }

    public boolean isActive() { return status == Status.ACTIVE; }

    @Override public String toString() {
        return "Course{" +
                "title='" + title + '\'' +
                ", instructor='" + instructorName + '\'' +
                ", hours=" + durationInHours +
                ", level=" + difficultyLevel +
                ", status=" + status +
                '}';
    }
}