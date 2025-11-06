package com.itca.asistenciapsicologica.services;

import com.itca.asistenciapsicologica.interfaces.ICitasAsisPsicologica;
import com.itca.asistenciapsicologica.interfaces.ICitasAsisPsicologicaService;
import com.itca.asistenciapsicologica.models.CitasAsisPsicologica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CitasAsisPsicologicaService implements ICitasAsisPsicologicaService {

    @Autowired
    private ICitasAsisPsicologica data;

    @Override
    public List<CitasAsisPsicologica> VerTodasCitas() {
        return (List<CitasAsisPsicologica>) data.viewCitsOne();
    }

    @Override
    public Optional<CitasAsisPsicologica> VerPorIDCitaAsisPsicologica(int id) {
        return data.findById(id);
    }

    @Override
    public int Guardar(CitasAsisPsicologica citasAsisPsicologica) {
        int respuesta = 0;

        CitasAsisPsicologica Respuesta = (CitasAsisPsicologica) data.save(citasAsisPsicologica);

        if (Respuesta != null) {
            respuesta = 1;
        }
        return respuesta;
    }

    @Override
    public void Eliminar(int id) {
        data.changeView(id);
    }

    @Override
    public List<CitasAsisPsicologica> BuscarTodosPorCarnetEstudiante(String carnetEstudiante) {
        return data.findAllByAlumno_CarnetAndVista(carnetEstudiante, "1");
    }

    @Override
    public int TieneCitasPendientesOrAgendadas(int carnetEstudiante) {
        return data.countPendingAndAgendedByEstudiante(String.valueOf(carnetEstudiante));
    }

    @Override
    public Optional<CitasAsisPsicologica> BuscarPorIDYCarnet(int idCita, String carnetEstudiante) {
        return data.findAllByIdCitaAndAlumno_CarnetAndVista( idCita,  carnetEstudiante, "1");
    }


}
