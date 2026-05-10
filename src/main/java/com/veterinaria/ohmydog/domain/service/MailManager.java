package com.veterinaria.ohmydog.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Component;

import javax.mail.MessagingException;
import javax.mail.internet.MimeMessage;
import java.time.LocalDate;
import java.time.LocalTime;

@Component
public class MailManager {
    @Autowired
    private JavaMailSender javaMailSender;
    @Value("${spring.mail.username}")
    private String sender;

    public void enviarMensajeAltaCliente(String mail, String username, String password){
        String mensaje = "Usted a sido dado de alta como cliente en la web de OhMyDog.\n\nUsuario: "+username+"\nContraseña: "+password+"\n\nRecuerde cambiar su contraseña al iniciar sesion por primera vez.\nSaludos, Support OhMyDog";
        String asunto = "Datos de cuenta de OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeBajaCliente(String mail, String nombre){
        String mensaje = "Hola "+nombre+", usted a sido dado de baja como cliente en la web de OhMyDog.\nSaludos, Support OhMyDog";
        String asunto = "Baja de cuenta en OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeAlta(String mail, String tipo){
        String mensaje = "Su publicacion de "+ tipo +" fue dado de alta en la web de OhMyDog.\nSaludos, Support OhMyDog";
        String asunto = "Publicacion creada en OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeBaja(String mail, String tipo){
        String mensaje = "Su publicacion de "+ tipo +" fue dado de baja en la web de OhMyDog.\nSaludos, Support OhMyDog";
        String asunto = "Publicacion eliminada en OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeCodigo(String mail, String codigo){
        String mensaje = "El codigo para eliminar su publicacion es: "+codigo+"\nSaludos, Support OhMyDog";
        String asunto = "Eliminar Publicacion de OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeUsuarioBaja(String mail, String codigo){
        String mensaje = "El codigo para eliminar su publicacion es: "+codigo+"\nSaludos, Support OhMyDog";
        String asunto = "Eliminar Publicacion de OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeRechazo(String mail, String tipo){
        String mensaje = "Su pedido de publicacion de "+ tipo +" fue rechazada.\nSaludos, Support OhMyDog";
        String asunto = "Publicacion rechazada, OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeContacto(String mail, String nombre, String mailContacto, String tipo){
        String mensaje = nombre +" quiere comunicarse con vos desde la pagina web de la veterinaria OhMyDog, por el motivo de tu publicacion de "+tipo+", comunicate con él mandadole un mail a "+mail+".\nSaludos, Support OhMyDog";
        String asunto = "Pedido de Contacto, OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mailContacto);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeTurnoCancelado(String mail, LocalDate fecha, LocalTime horario) {
        String mensaje = "Tu turno a sido cancelado.\nFecha:" + fecha + "\nHorario: " + horario + " \nSaludos, Support OhMyDog";
        String asunto = "Cancelacion de turno, OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeTurnoAceptado(String mail, LocalDate fecha, LocalTime horario){
        String mensaje = "Tu turno.\nFecha:" + fecha + "\nHorario: " + horario + " \nSaludos, Support OhMyDog";
        String asunto = "Nuevo turno, OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
    public void enviarMensajeTurnoRechazado(String mail, String username, LocalDate fecha, LocalTime horario){
        String mensaje = "El Turno del usuario "+username+":\nFecha:" + fecha + "\nHorario: " + horario + " \nFue dado de baja.\nSaludos, Support OhMyDog";
        String asunto = "Baja de turno, OhMyDog";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setTo(mail);
        simpleMailMessage.setFrom(sender);
        simpleMailMessage.setSubject(asunto);
        simpleMailMessage.setText(mensaje);
        javaMailSender.send(simpleMailMessage);
    }
}
