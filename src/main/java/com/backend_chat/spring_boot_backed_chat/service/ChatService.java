package com.backend_chat.spring_boot_backed_chat.service;

import com.backend_chat.spring_boot_backed_chat.models.documents.Mensaje;

import java.util.List;

public interface ChatService {

    public List<Mensaje> obtenerUltimos10Mensajes();

    public Mensaje guardar(Mensaje mensaje);

}
