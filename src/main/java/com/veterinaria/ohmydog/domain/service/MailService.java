package com.veterinaria.ohmydog.domain.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class MailService {
    @Autowired
    private MailManager mailManager;

    @Async("mailAsync")
    public void sendMessageAltaCliente(String mail, String username, String password){
        mailManager.enviarMensajeAltaCliente(mail,username,password);
    }
    @Async("mailAsync")
    public void sendMenssageBajaCliente(String mail, String nombre){
        mailManager.enviarMensajeBajaCliente(mail,nombre);
    }
    @Async("mailAsync")
    public void sendMessageAlta(String mail,String tipo){
        mailManager.enviarMensajeAlta(mail,tipo);
    }
    @Async("mailAsync")
    public void sendMessageBaja(String mail,String tipo){
        mailManager.enviarMensajeBaja(mail,tipo);
    }
    @Async("mailAsync")
    public void sendMessageCodigo(String mail, String codigo){
        mailManager.enviarMensajeCodigo(mail,codigo);
    }
    @Async("mailAsync")
    public void sendMessageUsuarioBaja(String mail,String codigo){
        mailManager.enviarMensajeUsuarioBaja(mail,codigo);
    }
    @Async("mailAsync")
    public void sendMenssageDenegado(String mail, String tipo){
        mailManager.enviarMensajeRechazo(mail,tipo);
    }
    @Async("mailAsync")
    public void sendMessageContacto(String mail, String nombre, String mailContacto, String tipo){
        mailManager.enviarMensajeContacto(mail, nombre, mailContacto, tipo);
    }
    @Async("mailAsync")
    public void sendMessageBajaTurno(String mail, LocalDate fecha, LocalTime horario){
        mailManager.enviarMensajeTurnoCancelado(mail,fecha,horario);
    }
    @Async("mailAsync")
    public void sendMessageNuevoTurno(String mail, LocalDate fecha, LocalTime horario){
        mailManager.enviarMensajeTurnoAceptado(mail,fecha,horario);
    }
    @Async("mailAsync")
    public void sendMessageBajaTurno(String mail, String username, LocalDate fecha, LocalTime horario){
        mailManager.enviarMensajeTurnoRechazado(mail,username,fecha,horario);
    }
}
