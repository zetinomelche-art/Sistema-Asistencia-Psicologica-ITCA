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
}