package com.itca.asistenciapsicologica.interfaces;

import com.itca.asistenciapsicologica.models.UsersAsistPsicologica;

import java.util.List;
import java.util.Optional;

public interface IUsersAsistPsicologicaService {

    public Optional<UsersAsistPsicologica>BuscarPorCorroCarnet(String correo, int carnet);
public Optional<UsersAsistPsicologica>BUscarPorCarnetAndVista(int carnet,  String vista);

    public List<UsersAsistPsicologica> VerTodosUsers();
    public Optional<UsersAsistPsicologica>  VerPorIDCitaAsisPsicologica(int carnet);
    public int GuardarUserAsistPsicologica(UsersAsistPsicologica usersAsistPsicologica);
    public void EliminarUserAsistPsicologica(int carnet);
    public List<UsersAsistPsicologica>BuscarAlAdmin(UsersAsistPsicologica.Rol rol);
}
