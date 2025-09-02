package com.academiadev.model;

import java.time.LocalDateTime;
import java.util.Objects;

public class Enrollment {
    private final Student student;
    private final Course course;
    private int progress; // 0..100
    private boolean active;
    private final LocalDateTime createdAt;

    public Enrollment(Student student, Course course) {
        this.student = Objects.requireNonNull(student);
        this.course = Objects.requireNonNull(course);
        this.progress = 0;
        this.active = true;
        this.createdAt = LocalDateTime.now();
    }

    public Student getStudent() { return student; }
    public Course getCourse() { return course; }
    public int getProgress() { return progress; }
    public boolean isActive() { return active; }
    public LocalDateTime getCreatedAt() { return createdAt; }

    public void updateProgress(int progress) {
        if (progress < 0 || progress > 100) throw new IllegalArgumentException("Progress must be 0..100");
        this.progress = progress;
    }

    public void cancel() { this.active = false; }

    @Override public String toString() {
        return "Enrollment{" + student.getEmail() + ", course='" + course.getTitle() + "', progress=" + progress + ", active=" + active + '}';
    }
}