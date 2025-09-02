package com.academiadev.services;

import com.academiadev.data.InitialData;
import com.academiadev.models.Enrollment;
import com.academiadev.models.User;

import java.util.Map;
import java.util.stream.Collectors;

public class ReportService {

    public Map<String, Long> matriculasPorCurso() {
        return InitialData.getEnrollments().stream()
                .collect(Collectors.groupingBy(e -> e.getCourse().getNome(), Collectors.counting()));
    }

    public Map<String, String> cursosPorAluno() {
        return InitialData.getEnrollments().stream()
                .collect(Collectors.groupingBy(
                        e -> e.getUser().getNome(),
                        Collectors.mapping(e -> e.getCourse().getNome(), Collectors.joining(", "))
                ));
    }

    public long totalUsuarios() {
        return InitialData.getUsers().size();
    }

    public long totalMatriculas() {
        return InitialData.getEnrollments().size();
    }
}
