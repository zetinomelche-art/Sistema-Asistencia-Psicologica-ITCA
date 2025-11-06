package com.itca.asistenciapsicologica.controllers;

import com.itca.asistenciapsicologica.models.Alumno;
import com.itca.asistenciapsicologica.models.CitasAsisPsicologica;
import com.itca.asistenciapsicologica.models.UsersAsistPsicologica;
import com.itca.asistenciapsicologica.services.AlumnoService;
import com.itca.asistenciapsicologica.services.CitasAsisPsicologicaService;
import com.itca.asistenciapsicologica.services.Email;
import com.itca.asistenciapsicologica.services.IUsersAsistPsicologicaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@CrossOrigin(
        origins = "http://127.0.0.1", // o el puerto que uses
        allowCredentials = "true",
        methods = {RequestMethod.GET, RequestMethod.POST, RequestMethod.PUT, RequestMethod.DELETE}
)
@RestController
@RequestMapping("/APS")
public class GeneralController {
    @Autowired
    private CitasAsisPsicologicaService citasAPSService;

    @Autowired
    AlumnoService alumnoService;

    @Autowired
    private IUsersAsistPsicologicaService usersAPSService;

    @Autowired
    private Email emailService;


    @PostMapping("/LogIn")
    public ResponseEntity<?> logIn(@RequestBody Map<String, String> map, HttpSession session) {
        String email = map.get("email");
        String carnet = map.get("carnet");

        Optional<Alumno> alumno = alumnoService.ListarPorEmailCarnet(email, carnet);
        if (alumno.isPresent()) {
            String rol = "Alumno";

            String codigoVerificacion = emailService.enviarCorreoVerificacion(email);

            // Crear sesión (Spring la crea automáticamente si no existe)
            session.setAttribute("email", email);
            session.setAttribute("carnet", carnet);
            session.setAttribute("Nombre", alumno.get().getNombre());
            session.setAttribute("Apellido", alumno.get().getApellido());
            session.setAttribute("codigoVerificacion", codigoVerificacion);
            session.setAttribute("rol", rol);
            session.setAttribute("IntentoRestantes", 10);

            String sessionId = session.getId();

            // Retornar el ID de sesión en la respuesta
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Codigo de inicio de session enviado");
            response.put("email", email);
            //response.put("sessionId", sessionId);
            //GeneralController
            //response.put("carnet", carnet);
            //response.put("Nombre", alumno.get().getNombre());
            //response.put("Apellido", alumno.get().getApellido());
            //response.put("CodigoVerificacion", codigoVerificacion);
            //response.put("rol", rol);
            return ResponseEntity.ok(response);
        } else {
            Optional<UsersAsistPsicologica> usersAsistPsicologica =
                    usersAPSService.BuscarPorCorroCarnet(email, Integer.parseInt(carnet));

            if (usersAsistPsicologica.isPresent()) {
                String rol = String.valueOf(usersAsistPsicologica.get().getRol());

                String codigoVerificacion = emailService.enviarCorreoVerificacion(email);

                session.setAttribute("email", email);
                session.setAttribute("carnet", carnet);
                session.setAttribute("Nombre", usersAsistPsicologica.get().getNombre());
                session.setAttribute("Apellido", usersAsistPsicologica.get().getApellido());
                session.setAttribute("codigoVerificacion", codigoVerificacion);
                session.setAttribute("rol", rol);
                session.setAttribute("IntentoRestantes", 10);

                String sessionId = session.getId();

                // Retornar el ID de sesión en la respuesta
                Map<String, Object> response = new HashMap<>();
                response.put("mensaje", "Codigo de inicio de session enviado");
                response.put("email", email);
                //response.put("sessionId", sessionId);
                //GeneralController
                //response.put("carnet", carnet);
                //response.put("Nombre", usersAsistPsicologica.get().getNombre());
                //response.put("Apellido", usersAsistPsicologica.get().getApellido());
                //response.put("CodigoVerificacion", codigoVerificacion);
                //response.put("rol", rol);
                return ResponseEntity.ok(response);
            }
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No existe el usuario");
    }

    @PostMapping("/LogIn/Verify")
    public ResponseEntity<?> logInVerify(@RequestBody Map<String, String> map, HttpSession session) {
        String codigoIngresado = map.get("codigoVerificacion");

        // Obtiene los datos almacenados en la sesión actual
        String codigoGuardado = (String) session.getAttribute("codigoVerificacion");
        Integer intentos = (Integer) session.getAttribute("IntentoRestantes");


        if (intentos <= 0) {
            // Invalida (borra) la sesión actual
            session.invalidate();
            return ResponseEntity
                    .status(HttpStatus.FORBIDDEN)
                    .body("Has excedido el número máximo de intentos. Realizar de nuevo el proveso de verificacion");
        }

        // Comparar códigos
        if (codigoGuardado.equals(codigoIngresado)) {
            // Código correcto
            String rol = session.getAttribute("rol").toString();
            String email = session.getAttribute("email").toString();
            String carnet = session.getAttribute("carnet").toString();
            String nombre = session.getAttribute("Nombre").toString();
            String apellido = session.getAttribute("Apellido").toString();

            // Crear un mapa para devolver los datos en formato JSON
            Map<String, Object> response = new HashMap<>();
            response.put("mensaje", "Verificación exitosa. Acceso permitido.");
            response.put("rol", rol);
            response.put("email", email);
            response.put("carnet", carnet);
            response.put("nombre", nombre);
            response.put("apellido", apellido);

            // Retornar el JSON
            return ResponseEntity.ok(response);

        } else {
            session.setAttribute("IntentoRestantes", intentos - 1);
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body("Código incorrecto. Intentos restantes: " + (intentos - 1));
        }
    }


    //Obtener las citas solo para alumnos
    @GetMapping("/citas/alumno")
    public ResponseEntity<?> VerTodasPorCarnetEstudiante(HttpSession session) {
        String rol = session.getAttribute("rol").toString();

        if (!Objects.equals(rol, "Alumno")) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Solo accesible para el alumno");
        }

        String carnetSession = session.getAttribute("carnet").toString();
        String carnet = carnetSession;

        List<CitasAsisPsicologica> citas = citasAPSService.BuscarTodosPorCarnetEstudiante(carnet);

        if (citas.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No existen citas para este alumno");
        } else {
            return ResponseEntity.ok(citas);
        }
    }

    //BuscarPorId unicamente accesible para el alumno
    @GetMapping("/citas/buscarPorIDCita/{idCita}")
    public ResponseEntity<?> BuscarPorId(@PathVariable("idCita") int idCita, HttpSession session) {
        String carnetEstudiante = session.getAttribute("carnet").toString();
        Optional<CitasAsisPsicologica> citasAsisPsicologica = citasAPSService.BuscarPorIDYCarnet(idCita, carnetEstudiante);

        if (citasAsisPsicologica.isPresent()) {
            return  ResponseEntity.ok(citasAsisPsicologica.get());
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Cita no encontrada");
        }
    }

    //Agendar una cita, solo alumnos
    @PostMapping("/citas/guardar")
    public ResponseEntity<String> guardarCita(@RequestBody CitasAsisPsicologica cita, HttpSession session) {

        String carnetSession = session.getAttribute("carnet").toString();

        int tieneCitaPendientesAgendadas = citasAPSService.TieneCitasPendientesOrAgendadas(Integer.parseInt(carnetSession));

        if (tieneCitaPendientesAgendadas > 0) {
            return ResponseEntity.badRequest().body("No es posible agendar otra cita, dado que ya cuenta con citas Pendiente o Agendadas");
        }

        List<UsersAsistPsicologica> admins = usersAPSService.BuscarAlAdmin(UsersAsistPsicologica.Rol.Admin);

        if (admins.isEmpty()) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error: NO existe admin");
        }

        String correoAdmin = admins.get(0).getCorreo();


        // Crear un objeto Alumno con solo el carnet
        Alumno alumno = new Alumno();
        alumno.setCarnet(carnetSession);

        // Asignar el alumno a la cita
        cita.setAlumno(alumno);

        int resultado = citasAPSService.Guardar(cita);
        if (resultado == 1) {

            String nombreAlumno = session.getAttribute("Nombre").toString();
            String apellido = session.getAttribute("Apellido").toString();
            String carrera = cita.getCarreraEstudiante();
            String grupo = cita.getGrupoEstudiante();
            String seccion = cita.getSeccionaEstudiate();
            String nota = cita.getDetalleAlumno();
            emailService.enviarCorreoNuevaSolicitud(nombreAlumno, apellido, carnetSession, carrera, grupo, seccion, nota, correoAdmin);
            return ResponseEntity.ok("Cita generada correctamente.");
        } else {
            return ResponseEntity.badRequest().body("No se pudo guardar la cita.");
        }
    }

    // actualizar cita en esta ocasion no enviar correo al actualizar
    @PostMapping("/citas/actualizar")
    public ResponseEntity<String> actualizarCita(@RequestBody CitasAsisPsicologica cita, HttpSession session) {
        String rol = session.getAttribute("rol").toString();
        if (!Objects.equals(rol, "Alumno")){
            return ResponseEntity.badRequest().body("Acceso solo para alumno");
        }

        String carnetSession = session.getAttribute("carnet").toString();
        // Crear un objeto Alumno con solo el carnet
        Alumno alumno = new Alumno();
        alumno.setCarnet(carnetSession);

        // Asignar el alumno a la cita
        cita.setAlumno(alumno);
        int resultado = citasAPSService.Guardar(cita);
        if (resultado == 1) {
            return ResponseEntity.ok("Cita actualizada correctamente.");
        } else {
            return ResponseEntity.badRequest().body("No se pudo actualizar la cita.");
        }
    }


    // Obtener todas las citas con vista = '1',solo Admin
    @GetMapping("/citas/ver")
    public ResponseEntity<?> verCitas(HttpSession session) {
        String rolSession = session.getAttribute("rol").toString();

        if (rolSession.equals("Admin")) {
            List<CitasAsisPsicologica> citas = citasAPSService.VerTodasCitas();
            return ResponseEntity.ok(citas);
        }

        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("");
    }

    //Acceso solo el Admin y Psicolgo agendar una cita Parte 1
    @GetMapping("/citas/agendar/{idCita}")
    public ResponseEntity<?> AgendarCita(@PathVariable("idCita") int idCita, HttpSession session) {
        String rolSession = session.getAttribute("rol").toString();
        if (rolSession.equals("Admin")) {
            Optional<CitasAsisPsicologica> citaAPSEdit = citasAPSService.VerPorIDCitaAsisPsicologica(idCita);
            if (citaAPSEdit.isPresent()) {
                return ResponseEntity.ok(citaAPSEdit.get());
            } else {
                return ResponseEntity
                        .status(HttpStatus.NOT_FOUND)
                        .body("Cita no encontrada");
            }
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("");
        }
    }

    //Acceso solo el Admin agendar una cita Parte 2. Agendar la primera session
    @PostMapping("/citas/agendar/fin")
    public ResponseEntity<?> AgendarCitaFin(@RequestBody CitasAsisPsicologica citasAsisPsicologica, HttpSession session) {
        String rolSession = session.getAttribute("rol").toString();
        if (rolSession.equals("Admin")) {

            int respuesta = citasAPSService.Guardar(citasAsisPsicologica);

            if (respuesta == 1) {

                String carnetAlumno = citasAsisPsicologica.getAlumno().getCarnet();

                Optional<Alumno> alumno = alumnoService.ListarPorCarnet(carnetAlumno);
                String nombreAlumno = alumno.get().getNombre();
                String apellidoAlumno = alumno.get().getApellido();
                String destinatarioAlumnoEmail = alumno.get().getEmail();
                String fecha = String.valueOf(citasAsisPsicologica.getFechaAsignada());
                String hora = String.valueOf(citasAsisPsicologica.getHoraAsignada());
                String nota = String.valueOf(citasAsisPsicologica.getDetalleAdmin());

                String idPsicolgo = String.valueOf(citasAsisPsicologica.getPsicologo().getCarnet());

                Optional<UsersAsistPsicologica> usersAsistPsicologica = usersAPSService.BUscarPorCarnetAndVista(Integer.parseInt(idPsicolgo), "1");

                String nombrePsicologo = usersAsistPsicologica.get().getNombre();
                String apellidoPsicologo = usersAsistPsicologica.get().getApellido();
                String destinatarioPsicologCorreo = usersAsistPsicologica.get().getCorreo();

                String nombreCompletoPsicolgo = nombrePsicologo + " " + apellidoPsicologo;
                String nombreCompletoAlumno = nombreAlumno + " " + apellidoAlumno;

                emailService.enviarCorreoCitaAgendada(nombreAlumno, apellidoAlumno, fecha, hora, nombreCompletoPsicolgo, nota, destinatarioAlumnoEmail);

                emailService.enviarCorreoNuevaSesionAsignada(nombrePsicologo, apellidoPsicologo, fecha, hora, nombreCompletoAlumno, destinatarioPsicologCorreo);

                return ResponseEntity
                        .status(HttpStatus.CREATED)
                        .body("Cita agendada correctamente");
            } else {
                return ResponseEntity
                        .status(HttpStatus.BAD_REQUEST)
                        .body("Error al agendar la cita");
            }


        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("");
        }
    }

    //Eliminar acceso unicament para Psicologo y admin
    @DeleteMapping("/citas/eliminar/{id}")
    public ResponseEntity<String> eliminarCita(@PathVariable int id, HttpSession session) {

        String rolSession = session.getAttribute("rol").toString();
        if (rolSession.equals("Admin") || rolSession.equals("Psicologo")) {
            citasAPSService.Eliminar(id);
            return ResponseEntity.ok("Cita eliminada");
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("");
        }
    }


    //Agendar cita para admin
    //++++++++++++++++++USUARIOS CRUD+++++++++++++++++++++

    //Buscar por carnet unicamente el admin
    @GetMapping("/usuarios/buscar/{carnet}")
    public ResponseEntity<?> BuscarPorCarnet(@PathVariable("carnet") int carnet, HttpSession session) {
        String rolSession = session.getAttribute("rol").toString();
        if (rolSession.equals("Admin")) {
            Optional<UsersAsistPsicologica> usersAsistPsicologica = usersAPSService.BUscarPorCarnetAndVista(carnet, "1");
            if (usersAsistPsicologica.isPresent()) {
                return ResponseEntity.status(HttpStatus.OK).body(usersAsistPsicologica.get());
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body("");
            }
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("");
        }
    }


    // Obtener todos los usuarios con vista = '1' unicamente lo puede acceder el admin
    @GetMapping("/usuarios/ver")
    public ResponseEntity<List<UsersAsistPsicologica>> verUsuarios(HttpSession session) {

        String rolSession = session.getAttribute("rol").toString();

        if (rolSession.equals("Admin")) {
            List<UsersAsistPsicologica> usuarios = usersAPSService.VerTodosUsers();
            return ResponseEntity.ok(usuarios);
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body(Collections.emptyList());
        }
    }

    // Guardar un nuevo usuario unicamente el admin puede acceder
    @PostMapping("/usuarios/guardar")
    public ResponseEntity<String> guardarUsuario(@RequestBody UsersAsistPsicologica user, HttpSession session) {

        String rolSession = session.getAttribute("rol").toString();
        if (rolSession.equals("Admin")) {
            int resultado = usersAPSService.GuardarUserAsistPsicologica(user);
            return resultado == 0
                    ? ResponseEntity.ok("Usuario guardado correctamente.")
                    : ResponseEntity.badRequest().body("No se pudo guardar el usuario.");
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("");
        }
    }


    // Cambiar vista (eliminar usuario logica)
    @DeleteMapping("/usuarios/eliminar/{id}")
    public ResponseEntity<String> eliminarUsuario(@PathVariable int id, HttpSession session) {

        String rolSession = session.getAttribute("rol").toString();
        if (rolSession.equals("Admin")) {
            usersAPSService.EliminarUserAsistPsicologica(id);
            return ResponseEntity.ok("Usuario eliminado");
        } else {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("");
        }

    }


    // Guardar una nueva cita
    //@PostMapping("/citas/guardar")
    //public ResponseEntity<String> guardarCita(@RequestBody CitasAsisPsicologica cita) {
    //    int resultado = citasAPSService.Guardar(cita);
    //    return resultado == 1
    //            ? ResponseEntity.ok("Cita guardada correctamente.")
    //            : ResponseEntity.badRequest().body("No se pudo guardar la cita.");
    //}

    // Cambiar vista (eliminar lógica)


    // Buscar usuario por correo y carnet
    @GetMapping("/usuarios/buscar")
    public ResponseEntity<?> buscarUsuario(@RequestParam String correo, @RequestParam int carnet) {
        return usersAPSService.BuscarPorCorroCarnet(correo, carnet)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }


    @PostMapping("/correo")
    public ResponseEntity<String> enviarCodigoVerificacion(@RequestBody Map<String, String> datos) {
        try {
            String destinatario = datos.get("correo");
            String codigo = String.valueOf(new Random().nextInt(900000) + 100000); // código 6 dígitos
            emailService.enviarCorreoVerificacion(destinatario);
            return ResponseEntity.ok("Correo de verificación enviado a " + destinatario);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Error al enviar correo: " + e.getMessage());
        }
    }

}
