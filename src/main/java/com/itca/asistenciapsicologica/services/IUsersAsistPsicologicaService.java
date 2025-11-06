package com.itca.asistenciapsicologica.services;

import com.itca.asistenciapsicologica.interfaces.IUsersAsistPsicologica;
import com.itca.asistenciapsicologica.models.UsersAsistPsicologica;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class IUsersAsistPsicologicaService implements com.itca.asistenciapsicologica.interfaces.IUsersAsistPsicologicaService {

    @Autowired
    private IUsersAsistPsicologica dataUsersAsistPsicologica;

    @Override
    public Optional<UsersAsistPsicologica> BuscarPorCorroCarnet(String correo, int carnet) {
        return dataUsersAsistPsicologica.findByCorreoAndCarnet(correo, carnet);
    }

    @Override
    public Optional<UsersAsistPsicologica> BUscarPorCarnetAndVista(int carnet, String vista) {
        return dataUsersAsistPsicologica.findByCarnetAndVista(carnet, vista);
    }

    @Override
    public List<UsersAsistPsicologica> VerTodosUsers() {
        return (List<UsersAsistPsicologica>)dataUsersAsistPsicologica.viewUsersOne();
    }

    @Override
    public Optional<UsersAsistPsicologica> VerPorIDCitaAsisPsicologica(int id) {
        return dataUsersAsistPsicologica.findById(id);
    }

    @Override
    public int GuardarUserAsistPsicologica(UsersAsistPsicologica usersAsistPsicologica) {
        int respuesta = 0;
        UsersAsistPsicologica Respuesta = (UsersAsistPsicologica)dataUsersAsistPsicologica.save(usersAsistPsicologica) ;
        if (Respuesta!=null) {
            respuesta = 0;
        }
        return respuesta;
    }

    @Override
    public void EliminarUserAsistPsicologica(int id) {
        dataUsersAsistPsicologica.changeViewUser(id);
    }

    @Override
    public List<UsersAsistPsicologica> BuscarAlAdmin(UsersAsistPsicologica.Rol rol) {
        return (List<UsersAsistPsicologica>)dataUsersAsistPsicologica.findByRol(rol);
    }
}
