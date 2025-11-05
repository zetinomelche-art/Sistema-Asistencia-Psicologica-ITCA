package com.itca.asistenciapsicologica.models;

import jakarta.persistence.*;

@Entity
@Table(name = "usersAsistPsicologica")
public class UsersAsistPsicologica {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "carnet")
    private int carnet;

    @Column(name = "correo", unique = true, length = 150)
    private String correo;

    @Column(name = "nombre", nullable = false, length = 200)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 200)
    private String apellido;

    @Enumerated(EnumType.STRING)
    @Column(name = "rol", columnDefinition = "ENUM('Admin','Psicologo') DEFAULT 'Psicologo'")
    private Rol rol = Rol.Psicologo;

    @Enumerated(EnumType.STRING)
    @Column(name = "estado", columnDefinition = "ENUM('Activo','Inactivo') DEFAULT 'Activo'")
    private Estado estado = Estado.Activo;

    @Column(name = "vista", columnDefinition = "ENUM('1','0') DEFAULT '1'")
    private String vista = "1";

    // ====== ENUMS ======
    public enum Rol {
        Admin,
        Psicologo
    }

    public enum Estado {
        Activo,
        Inactivo
    }

    public UsersAsistPsicologica() {
    }


    //For insert
    public UsersAsistPsicologica(String correo, String nombre, String apellido, Rol rol, Estado estado, String vista) {
        this.correo = correo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.rol = rol;
        this.estado = estado;
        this.vista = vista;
    }

    //For update
    public UsersAsistPsicologica(int carnet, String correo, String nombre, String apellido, Rol rol, Estado estado, String vista) {
        this.carnet = carnet;
        this.correo = correo;
        this.nombre = nombre;
        this.apellido = apellido;
        this.rol = rol;
        this.estado = estado;
        this.vista = vista;
    }

    public int getCarnet() {
        return carnet;
    }

    public void setCarnet(int carnet) {
        this.carnet = carnet;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getApellido() {
        return apellido;
    }

    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    public Estado getEstado() {
        return estado;
    }

    public void setEstado(Estado estado) {
        this.estado = estado;
    }

    public String getVista() {
        return vista;
    }

    public void setVista(String vista) {
        this.vista = vista;
    }
}
