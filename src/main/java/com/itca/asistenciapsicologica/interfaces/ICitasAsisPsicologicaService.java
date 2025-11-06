package com.itca.asistenciapsicologica.interfaces;

import com.itca.asistenciapsicologica.models.CitasAsisPsicologica;

import java.util.List;
import java.util.Optional;

public interface ICitasAsisPsicologicaService {

    public List<CitasAsisPsicologica> VerTodasCitas();
    public Optional<CitasAsisPsicologica> VerPorIDCitaAsisPsicologica(int id);
    public int Guardar(CitasAsisPsicologica citasAsisPsicologica);
    public void Eliminar(int id);
    public List<CitasAsisPsicologica> BuscarTodosPorCarnetEstudiante(String carnetEstudiante);
    public int TieneCitasPendientesOrAgendadas (int carnetEstudiante);

    public Optional<CitasAsisPsicologica>BuscarPorIDYCarnet(int idCita, String carnetEstudiante);
}
