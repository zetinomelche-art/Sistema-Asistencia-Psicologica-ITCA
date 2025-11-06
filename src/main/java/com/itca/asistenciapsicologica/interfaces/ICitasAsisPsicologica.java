package com.itca.asistenciapsicologica.interfaces;

import com.itca.asistenciapsicologica.models.CitasAsisPsicologica;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ICitasAsisPsicologica extends CrudRepository<CitasAsisPsicologica, Integer> {


    @Query("SELECT COUNT(c) FROM CitasAsisPsicologica c " +
            "WHERE c.alumno.carnet = :carnet " +
            "AND (c.estado = 'Pendiente' OR c.estado = 'Agendada')")
    int countPendingAndAgendedByEstudiante(@Param("carnet") String carnet);


    @Query("SELECT c FROM CitasAsisPsicologica c WHERE c.vista = '1'")
    List<CitasAsisPsicologica> viewCitsOne();

    // Ver las citas de un alumno por carnet y vista
    List<CitasAsisPsicologica> findAllByAlumno_CarnetAndVista(String carnet, String vista);

    @Modifying
    @Transactional
    @Query("UPDATE CitasAsisPsicologica c SET c.vista = '0' WHERE c.idCita = :idCita")
    void changeView(int idCita);

    Optional<CitasAsisPsicologica> findAllByIdCitaAndAlumno_CarnetAndVista(int idCita, String alumnoCarnet, String vista);
}
