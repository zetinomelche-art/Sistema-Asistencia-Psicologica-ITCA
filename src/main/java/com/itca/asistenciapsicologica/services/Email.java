package com.itca.asistenciapsicologica.services;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.util.Random;

@Service
public class Email {

    @Autowired
    private JavaMailSender mailSender;

    public void enviarCorreo(String destinatario, String asunto, String cuerpo) {
        SimpleMailMessage mensaje = new SimpleMailMessage();
        mensaje.setFrom("emerson.zetino24@itca.edu.sv");
        mensaje.setTo(destinatario);
        mensaje.setSubject(asunto);
        mensaje.setText(cuerpo);
        mailSender.send(mensaje);
    }


    public String enviarCorreoVerificacion(String destinatario) {

        // Genera un código de 6 dígitos aleatorio
        String codigo = String.valueOf(new Random().nextInt(900000) + 100000);

        String asunto = "Código de verificación - Asistencia Psicológica ITCA";

        String cuerpoHtml = """
            <html lang="es">
            <body style="font-family: Arial, sans-serif; padding: 20px; background-color: #f5f5f5; color: #000;">
                <style>
                    .contenedor {
                        border: 2px solid #000000;
                        background-color: #ffffff;
                        border-radius: 10px;
                        box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
                        padding: 20px;
                        max-width: 500px;
                        margin: auto;
                    }
                    .titulo {
                        color: #2e7d32;
                        text-align: center;
                    }
                    .codigo {
                        font-size: 36px;
                        color: #43a047;
                        font-weight: bold;
                        border-radius: 5px;
                        padding: 5px;
                    }
                    .nota {
                        font-size: 12px;
                        color: #4caf50;
                        text-align: center;
                    }
                    @media (prefers-color-scheme: dark) {
                        body {
                            background-color: #121212 !important;
                            color: #ffffff !important;
                        }
                        .contenedor {
                            border-color: #ffffff !important;
                            background-color: #1e1e1e !important;
                            box-shadow: 0 0 10px rgba(255, 255, 255, 0.1);
                        }
                        .titulo {
                            color: #81c784 !important;
                        }
                        .codigo {
                            color: #a5d6a7 !important;
                        }
                        .nota {
                            color: #81c784 !important;
                        }
                    }
                </style>
                <div class="contenedor">
                    <h2 class="titulo">Verificación de correo</h2>
                    <p>Hola,</p>
                    <p>Para poder ingresar al sistema de Asistencia Psicológica necesitamos verificar tu correo. Tu código de verificación es:</p>
                    <div style="text-align: center; margin: 20px 0;">
                        <span class="codigo">%s</span>
                    </div>
                    <p>Por favor, utiliza este código para completar tu proceso de verificación.</p>
                    <p class="nota">Este código expira en 10 minutos y tienes un máximo de 10 intentos.</p>
                </div>
            </body>
            </html>
            """.formatted(codigo);

        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

            helper.setFrom("emerson.zetino24@itca.edu.sv");
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(cuerpoHtml, true);

            mailSender.send(mensaje);

        } catch (Exception e) {
            System.err.println("Error al enviar correo: " + e.getMessage());
            throw new RuntimeException("Error al enviar correo de verificación", e);
        }
        // Retorna el código generado
        return codigo;
    }

    public void enviarCorreoNuevaSolicitud(String nombre, String apellido, String carnet,
                                           String carrera, String grupo, String seccion,
                                           String nota, String destinatario) {

        String asunto = "Nueva Solicitud de Asistencia Psicológica";

        String cuerpoHtml = """
        <html lang="es">
        <body style="font-family: Arial, sans-serif; padding: 20px; background-color: #f5f5f5; color: #000;">
            <style>
                .contenedor {
                    border: 2px solid #000000;
                    background-color: #ffffff;
                    border-radius: 10px;
                    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
                    padding: 20px;
                    max-width: 600px;
                    margin: auto;
                }
                .titulo {
                    color: #2e7d32;
                    text-align: center;
                    font-size: 22px;
                    margin-bottom: 10px;
                }
                .texto {
                    font-size: 16px;
                    color: #000000;
                }
                .detalle {
                    background-color: #e8f5e9;
                    border-left: 5px solid #43a047;
                    padding: 10px 15px;
                    margin: 15px 0;
                    border-radius: 5px;
                }
                .nota {
                    font-size: 12px;
                    color: #4caf50;
                    text-align: center;
                    margin-top: 15px;
                }
                @media (prefers-color-scheme: dark) {
                    body {
                        background-color: #121212 !important;
                        color: #ffffff !important;
                    }
                    .contenedor {
                        border-color: #ffffff !important;
                        background-color: #1e1e1e !important;
                        box-shadow: 0 0 10px rgba(255, 255, 255, 0.1);
                    }
                    .titulo {
                        color: #81c784 !important;
                    }
                    .detalle {
                        background-color: #2e7d32 !important;
                        border-left-color: #a5d6a7 !important;
                    }
                    .nota {
                        color: #81c784 !important;
                    }
                }
            </style>
            <div class="contenedor">
                <h2 class="titulo">Nueva Solicitud de Asistencia Psicológica</h2>
                <p class="texto">El alumno <strong>%s %s</strong> (Carnet: <strong>%s</strong>) ha hecho una nueva solicitud de asistencia psicológica.</p>

                <div class="detalle">
                    <p><strong>Carrera:</strong> %s</p>
                    <p><strong>Grupo:</strong> %s</p>
                    <p><strong>Sección:</strong> %s</p>
                    %s
                </div>

                <p class="nota">Este mensaje fue generado automáticamente por el sistema de Asistencia Psicológica ITCA.</p>
            </div>
        </body>
        </html>
        """.formatted(
                nombre, apellido, carnet, carrera, grupo, seccion,
                (nota != null && !nota.isBlank())
                        ? "<p><strong>Nota:</strong> " + nota + "</p>"
                        : ""
        );

        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

            helper.setFrom("emerson.zetino24@itca.edu.sv");
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(cuerpoHtml, true);

            mailSender.send(mensaje);

        } catch (Exception e) {
            System.err.println("Error al enviar correo de solicitud: " + e.getMessage());
            throw new RuntimeException("Error al enviar correo de nueva solicitud", e);
        }
    }

    public void enviarCorreoCitaAgendada(String nombreAlumno, String apellidoAlumno,
                                         String fecha, String hora, String nombrePsicologo,
                                         String nota, String destinatario) {

        String asunto = "Se ha agendado tu solicitud de Asistencia Psicológica";

        String cuerpoHtml = """
        <html lang="es">
        <body style="font-family: Arial, sans-serif; padding: 20px; background-color: #f5f5f5; color: #000;">
            <style>
                .contenedor {
                    border: 2px solid #000000;
                    background-color: #ffffff;
                    border-radius: 10px;
                    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
                    padding: 20px;
                    max-width: 600px;
                    margin: auto;
                }
                .titulo {
                    color: #2e7d32;
                    text-align: center;
                    font-size: 22px;
                    margin-bottom: 10px;
                }
                .texto {
                    font-size: 16px;
                    color: #000000;
                }
                .detalle {
                    background-color: #e8f5e9;
                    border-left: 5px solid #43a047;
                    padding: 10px 15px;
                    margin: 15px 0;
                    border-radius: 5px;
                }
                .nota {
                    font-size: 12px;
                    color: #4caf50;
                    text-align: center;
                    margin-top: 15px;
                }
                @media (prefers-color-scheme: dark) {
                    body {
                        background-color: #121212 !important;
                        color: #ffffff !important;
                    }
                    .contenedor {
                        border-color: #ffffff !important;
                        background-color: #1e1e1e !important;
                        box-shadow: 0 0 10px rgba(255, 255, 255, 0.1);
                    }
                    .titulo {
                        color: #81c784 !important;
                    }
                    .detalle {
                        background-color: #2e7d32 !important;
                        border-left-color: #a5d6a7 !important;
                    }
                    .nota {
                        color: #81c784 !important;
                    }
                }
            </style>
            <div class="contenedor">
                <h2 class="titulo">Cita Agendada</h2>
                <p class="texto">Hola <strong>%s %s</strong>,</p>
                <p class="texto">Queremos informarte que tu cita ha sido agendada. A continuación te compartimos los detalles:</p>

                <div class="detalle">
                    <p><strong>Fecha:</strong> %s</p>
                    <p><strong>Hora:</strong> %s</p>
                    <p><strong>Encargado:</strong> %s</p>
                    %s
                </div>

                <p class="texto">Te deseamos un excelente día.</p>
                <p class="nota">Este mensaje fue generado automáticamente por el sistema de Asistencia Psicológica ITCA.</p>
            </div>
        </body>
        </html>
        """.formatted(
                nombreAlumno, apellidoAlumno, fecha, hora, nombrePsicologo,
                (nota != null && !nota.isBlank())
                        ? "<p><strong>Nota:</strong> " + nota + "</p>"
                        : ""
        );

        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

            helper.setFrom("emerson.zetino24@itca.edu.sv");
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(cuerpoHtml, true);

            mailSender.send(mensaje);

        } catch (Exception e) {
            System.err.println("Error al enviar correo de cita agendada: " + e.getMessage());
            throw new RuntimeException("Error al enviar correo de cita agendada", e);
        }
    }


    public void enviarCorreoNuevaSesionAsignada(String nombrePsicologo, String apellidoPsicologo,
                                                String fecha, String hora, String nombreAlumno,
                                                String destinatario) {

        String asunto = "Te asignaron una nueva sesión";

        String cuerpoHtml = """
        <html lang="es">
        <body style="font-family: Arial, sans-serif; padding: 20px; background-color: #f5f5f5; color: #000;">
            <style>
                .contenedor {
                    border: 2px solid #000000;
                    background-color: #ffffff;
                    border-radius: 10px;
                    box-shadow: 0 0 10px rgba(0, 0, 0, 0.1);
                    padding: 20px;
                    max-width: 600px;
                    margin: auto;
                }
                .titulo {
                    color: #2e7d32;
                    text-align: center;
                    font-size: 22px;
                    margin-bottom: 10px;
                }
                .texto {
                    font-size: 16px;
                    color: #000000;
                }
                .detalle {
                    background-color: #e8f5e9;
                    border-left: 5px solid #43a047;
                    padding: 10px 15px;
                    margin: 15px 0;
                    border-radius: 5px;
                }
                .nota {
                    font-size: 12px;
                    color: #4caf50;
                    text-align: center;
                    margin-top: 15px;
                }
                @media (prefers-color-scheme: dark) {
                    body {
                        background-color: #121212 !important;
                        color: #ffffff !important;
                    }
                    .contenedor {
                        border-color: #ffffff !important;
                        background-color: #1e1e1e !important;
                        box-shadow: 0 0 10px rgba(255, 255, 255, 0.1);
                    }
                    .titulo {
                        color: #81c784 !important;
                    }
                    .detalle {
                        background-color: #2e7d32 !important;
                        border-left-color: #a5d6a7 !important;
                    }
                    .nota {
                        color: #81c784 !important;
                    }
                }
            </style>
            <div class="contenedor">
                <h2 class="titulo">Nueva sesión asignada</h2>
                <p class="texto">Hola <strong>%s %s</strong>,</p>
                <p class="texto">Queremos informarte que el administrador te ha asignado una nueva sesión.</p>

                <div class="detalle">
                    <p><strong>Fecha:</strong> %s</p>
                    <p><strong>Hora:</strong> %s</p>
                    <p><strong>Alumno asignado:</strong> %s</p>
                </div>

                <p class="texto">Que tengas un feliz día.</p>
                <p class="nota">Este mensaje fue generado automáticamente por el sistema de Asistencia Psicológica ITCA.</p>
            </div>
        </body>
        </html>
        """.formatted(nombrePsicologo, apellidoPsicologo, fecha, hora, nombreAlumno);

        try {
            MimeMessage mensaje = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mensaje, true);

            helper.setFrom("emerson.zetino24@itca.edu.sv");
            helper.setTo(destinatario);
            helper.setSubject(asunto);
            helper.setText(cuerpoHtml, true);

            mailSender.send(mensaje);

        } catch (Exception e) {
            System.err.println("Error al enviar correo de nueva sesión: " + e.getMessage());
            throw new RuntimeException("Error al enviar correo de nueva sesión asignada", e);
        }
    }



}