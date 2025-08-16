package com.daffidev.alurarest.repository;

import com.daffidev.alurarest.model.Curso;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    Curso findByNombre(String nombre);
}