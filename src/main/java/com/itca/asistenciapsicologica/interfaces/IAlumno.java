package com.itca.asistenciapsicologica.interfaces;

import com.itca.asistenciapsicologica.models.Alumno;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface IAlumno extends CrudRepository<Alumno, Integer> {

    Optional<Alumno> findByEmailAndCarnet(String correo, String carnet);
    Optional<Alumno> findByCarnet(String carnet);
}
