package com.itca.asistenciapsicologica.interfaces;

import com.itca.asistenciapsicologica.models.Alumno;

import java.util.Optional;

public interface IAlumnoService {
    public Optional<Alumno> ListarPorEmailCarnet(String email, String carnet);

    public Optional<Alumno> ListarPorCarnet(String carnet);

}
