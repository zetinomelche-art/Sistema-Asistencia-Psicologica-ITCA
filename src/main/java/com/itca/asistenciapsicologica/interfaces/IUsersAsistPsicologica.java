package com.itca.asistenciapsicologica.interfaces;

import com.itca.asistenciapsicologica.models.UsersAsistPsicologica;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface IUsersAsistPsicologica extends CrudRepository<UsersAsistPsicologica, Integer> {

    Optional<UsersAsistPsicologica> findByCorreoAndCarnet(String correo, int carnet);

    Optional<UsersAsistPsicologica> findByCarnetAndVista(int carnet, String vista);
    
    List<UsersAsistPsicologica> findByRol(UsersAsistPsicologica.Rol rol);
    

    @Modifying
    @Transactional
    @Query("UPDATE UsersAsistPsicologica u SET u.vista = '0' WHERE u.carnet = :carnet")
    void changeViewUser(int carnet);

    //Listar todos los usuarios con vista = '1'
    @Query("SELECT u FROM UsersAsistPsicologica u WHERE u.vista = '1'")
    List<UsersAsistPsicologica> viewUsersOne();

}