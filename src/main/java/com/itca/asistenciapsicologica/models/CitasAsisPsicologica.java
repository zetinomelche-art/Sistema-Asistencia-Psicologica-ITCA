package com.itca.asistenciapsicologica.models;

import jakarta.persistence.*;

import java.sql.Date;
import java.sql.Time;

@Entity
@Table(name = "citasAsisPsicologica")
public class CitasAsisPsicologica {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idCita")
    private int idCita;

    @ManyToOne(optional = true) // Puede ser null
    @JoinColumn(name = "idCarnetPsicologo", referencedColumnName = "carnet", nullable = true)
    private UsersAsistPsicologica psicologo;

    @Column(name = "carnetEstudiante", nullable = false)
    private int carnetEstudiante;

    @Column(name = "carreraEstudiante", length = 200)
    private String carreraEstudiante;

    @Column(name = "grupoEstudiante", length = 100)
    private String grupoEstudiante;

    @Column(name = "seccionaEstudiate", length = 50)
    private String seccionaEstudiate;

    @Column(name = "detalleAlumno", length = 500)
    private String detalleAlumno;

    @Column(name = "horaAsignada")
    private Time horaAsignada;

    @Column(name = "fechaAsignada")
    private Date fechaAsignada;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", columnDefinition = "ENUM('Agendada','Rechazada','Finalizada','Pendiente') DEFAULT 'Pendiente'")
    private Estado estado = Estado.Pendiente;

    @Column(name = "detalleAdmin", length = 500)
    private String detalleAdmin;

    @Column(name = "vista", columnDefinition = "ENUM('1','0') DEFAULT '1'")
    private String vista = "1";


    // ===== ENUM interno =====
    public enum Estado {
        Agendada,
        Rechazada,
        Finalizada,
        Pendiente
    }


    public CitasAsisPsicologica() {
    }

    public CitasAsisPsicologica(UsersAsistPsicologica psicologo, int carnetEstudiante, String carreraEstudiante, String grupoEstudiante, String seccionaEstudiate, String detalleAlumno, Time horaAsignada, Date fechaAsignada, Estado estado, String detalleAdmin, String vista) {
        this.psicologo = psicologo;
        this.carnetEstudiante = carnetEstudiante;
        this.carreraEstudiante = carreraEstudiante;
        this.grupoEstudiante = grupoEstudiante;
        this.seccionaEstudiate = seccionaEstudiate;
        this.detalleAlumno = detalleAlumno;
        this.horaAsignada = horaAsignada;
        this.fechaAsignada = fechaAsignada;
        this.estado = estado;
        this.detalleAdmin = detalleAdmin;
        this.vista = vista;
    }

    public CitasAsisPsicologica(int idCita, UsersAsistPsicologica psicologo, int carnetEstudiante, String carreraEstudiante, String grupoEstudiante, String seccionaEstudiate, String detalleAlumno, Time horaAsignada, Date fechaAsignada, Estado estado, String detalleAdmin, String vista) {
        this.idCita = idCita;
        this.psicologo = psicologo;
        this.carnetEstudiante = carnetEstudiante;
        this.carreraEstudiante = carreraEstudiante;
        this.grupoEstudiante = grupoEstudiante;
        this.seccionaEstudiate = seccionaEstudiate;
        this.detalleAlumno = detalleAlumno;
        this.horaAsignada = horaAsignada;
        this.fechaAsignada = fechaAsignada;
        this.estado = estado;
        this.detalleAdmin = detalleAdmin;
        this.vista = vista;
    }


    public int getIdCita() {
        return idCita;
    }

    public void setIdCita(int idCita) {
        this.idCita = idCita;
    }

    public UsersAsistPsicologica getPsicologo() {
        return psicologo;
    }

    public void setPsicologo(UsersAsistPsicologica psicologo) {
        this.psicologo = psicologo;
    }

    public int getCarnetEstudiante() {
        return carnetEstudiante;
    }

    public void setCarnetEstudiante(int carnetEstudiante) {
        this.carnetEstudiante = carnetEstudiante;
    }

    public String getCarreraEstudiante() {
        return carreraEstudiante;
    }

    public void setCarreraEstudiante(String carreraEstudiante) {
        this.carreraEstudiante = carreraEstudiante;
    }

    public String getGrupoEstudiante() {
        return grupoEstudiante;
    }

    public void setGrupoEstudiante(String grupoEstudiante) {
        this.grupoEstudiante = grupoEstudiante;
    }

    public String getSeccionaEstudiate() {
        return seccionaEstudiate;
    }

    public void setSeccionaEstudiate(String seccionaEstudiate) {
        this.seccionaEstudiate = seccionaEstudiate;
    }

    public String getDetalleAlumno() {
        return detalleAlumno;
    }

    public void setDetalleAlumno(String detalleAlumno) {
        this.detalleAlumno = detalleAlumno;
    }

    public Time getHoraAsignada() {
        return horaAsignada;
    }

    public void setHoraAsignada(Time horaAsignada) {
        this.horaAsignada = horaAsignada;
    }

    public Date getFechaAsignada() {
        return fechaAsignada;
    }

    public void setFechaAsignada(Date fechaAsignada) {
        this.fechaAsignada = fechaAsignada;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getDetalleAdmin() {
        return detalleAdmin;
    }

    public void setDetalleAdmin(String detalleAdmin) {
        this.detalleAdmin = detalleAdmin;
    }

    public String getVista() {
        return vista;
    }

    public void setVista(String vista) {
        this.vista = vista;
    }
}
