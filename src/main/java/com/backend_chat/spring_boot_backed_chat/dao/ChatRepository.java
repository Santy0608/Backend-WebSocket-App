package com.backend_chat.spring_boot_backed_chat.dao;


import com.backend_chat.spring_boot_backed_chat.models.documents.Mensaje;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface ChatRepository extends MongoRepository<Mensaje, String> {

    public List<Mensaje> findFirst10ByOrderByFechaDesc();



}
