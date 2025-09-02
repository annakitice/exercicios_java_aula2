package com.academiadev.data;

import com.academiadev.model.*;

import java.util.*;

public class InitialData {
    public final Map<String, Course> coursesByTitle = new HashMap<>();
    public final Map<String, User> usersByEmail = new HashMap<>();
    public final java.util.List<Enrollment> enrollments = new java.util.ArrayList<>();

    public InitialData() {
        // Cursos
        add(new Course("Java Fundamentals", "Introdução ao Java", "Ana Sousa", 20, DifficultyLevel.BEGINNER, Status.ACTIVE));
        add(new Course("Spring Boot API", "REST APIs com Spring", "Carlos Lima", 30, DifficultyLevel.INTERMEDIATE, Status.ACTIVE));
        add(new Course("Data Structures", "Estruturas de Dados", "Ana Sousa", 25, DifficultyLevel.INTERMEDIATE, Status.ACTIVE));
        add(new Course("Algorithms Advanced", "Algoritmos avançados", "Maria Silva", 40, DifficultyLevel.ADVANCED, Status.INACTIVE));
        add(new Course("Git e GitHub", "Controle de versão", "João Pedro", 8, DifficultyLevel.BEGINNER, Status.ACTIVE));

        // Usuários
        add(new Admin("Bruno Admin", "admin@academiadev.com"));
        add(new Student("Carla Estudante", "carla@academiadev.com", new BasicPlan()));
        add(new Student("Diego Dev", "diego@academiadev.com", new PremiumPlan()));
        add(new Student("Eva Eng", "eva@academiadev.com", new BasicPlan()));

        // Matrículas iniciais
        Student carla = (Student) usersByEmail.get("carla@academiadev.com");
        Student diego = (Student) usersByEmail.get("diego@academiadev.com");
        Course java = coursesByTitle.get("java fundamentals");
        Course spring = coursesByTitle.get("spring boot api");
        Course git = coursesByTitle.get("git e github");

        enrollments.add(new Enrollment(carla, java));
        enrollments.add(new Enrollment(carla, git));
        enrollments.add(new Enrollment(diego, java));
        enrollments.add(new Enrollment(diego, spring));
        enrollments.add(new Enrollment(diego, git));
    }

    private void add(Course c) { coursesByTitle.put(c.getTitle().toLowerCase(), c); }
    private void add(User u) { usersByEmail.put(u.getEmail().toLowerCase(), u); }
}
