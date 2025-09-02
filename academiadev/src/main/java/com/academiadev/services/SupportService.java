package com.academiadev.services;

import com.academiadev.data.InitialData;
import com.academiadev.models.SupportRequest;
import com.academiadev.models.User;

import java.util.LinkedList;
import java.util.Queue;

public class SupportService {

    private final Queue<SupportRequest> fila = InitialData.getSupportQueue();

    public void abrirChamado(User user, String descricao) {
        SupportRequest req = new SupportRequest(user, descricao);
        fila.add(req);
    }

    public SupportRequest atenderProximo() {
        return fila.poll();
    }

    public Queue<SupportRequest> listarFila() {
        return new LinkedList<>(fila);
    }
}
