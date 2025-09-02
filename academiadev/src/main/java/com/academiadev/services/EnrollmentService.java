package com.academiadev.services;

import com.academiadev.data.InitialData;
import com.academiadev.exceptions.BusinessException;
import com.academiadev.models.Course;
import com.academiadev.models.Enrollment;
import com.academiadev.models.User;

import java.util.List;

public class EnrollmentService {

    public List<Enrollment> listarMatriculas() {
        return InitialData.getEnrollments();
    }

    public void matricular(User user, Course course, String plano) {
        boolean jaMatriculado = InitialData.getEnrollments().stream()
                .anyMatch(e -> e.getUser().equals(user) && e.getCourse().equals(course));
        if (jaMatriculado) {
            throw new BusinessException("Usuário já está matriculado neste curso.");
        }

        Enrollment nova = new Enrollment(user, course, plano);
        InitialData.getEnrollments().add(nova);
    }

    public List<Enrollment> listarPorUsuario(User user) {
        return InitialData.getEnrollments().stream()
                .filter(e -> e.getUser().equals(user))
                .toList();
    }
}
