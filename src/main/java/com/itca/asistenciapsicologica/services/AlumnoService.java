package com.itca.asistenciapsicologica.services;

import com.itca.asistenciapsicologica.interfaces.IAlumno;
import com.itca.asistenciapsicologica.interfaces.IAlumnoService;
import com.itca.asistenciapsicologica.models.Alumno;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AlumnoService implements IAlumnoService {

    @Autowired
    private IAlumno alumno;

    @Override
    public Optional<Alumno> ListarPorEmailCarnet(String email, String carnet) {
        return alumno.findByEmailAndCarnet(email, carnet);
    }

    @Override
    public Optional<Alumno> ListarPorCarnet(String carnet) {
        return alumno.findByCarnet(carnet);
    }


}
