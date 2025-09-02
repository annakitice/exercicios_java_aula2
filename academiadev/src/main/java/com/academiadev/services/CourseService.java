package com.academiadev.services;

import com.academiadev.data.InitialData;
import com.academiadev.exceptions.BusinessException;
import com.academiadev.models.Course;

import java.util.List;

public class CourseService {

    public List<Course> listarCursos() {
        return InitialData.getCourses();
    }

    public Course buscarPorNome(String nome) {
        return InitialData.getCourses().stream()
                .filter(c -> c.getNome().equalsIgnoreCase(nome))
                .findFirst()
                .orElseThrow(() -> new BusinessException("Curso não encontrado: " + nome));
    }

    public void adicionarCurso(Course curso) {
        boolean existe = InitialData.getCourses().stream()
                .anyMatch(c -> c.getNome().equalsIgnoreCase(curso.getNome()));
        if (existe) {
            throw new BusinessException("Já existe um curso com esse nome: " + curso.getNome());
        }
        InitialData.getCourses().add(curso);
    }
}
