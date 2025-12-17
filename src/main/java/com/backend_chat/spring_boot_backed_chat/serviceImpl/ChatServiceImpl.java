package com.backend_chat.spring_boot_backed_chat.serviceImpl;


import com.backend_chat.spring_boot_backed_chat.dao.ChatRepository;
import com.backend_chat.spring_boot_backed_chat.models.documents.Mensaje;
import com.backend_chat.spring_boot_backed_chat.service.ChatService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ChatServiceImpl implements ChatService {

    @Autowired
    ChatRepository chatRepository;

    @Override
    public List<Mensaje> obtenerUltimos10Mensajes() {
        return chatRepository.findFirst10ByOrderByFechaDesc();
    }

    @Override
    public Mensaje guardar(Mensaje mensaje) {
        return chatRepository.save(mensaje);
    }

}
