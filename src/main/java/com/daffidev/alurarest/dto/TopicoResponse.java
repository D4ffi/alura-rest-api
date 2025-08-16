package com.daffidev.alurarest.dto;

import com.daffidev.alurarest.model.StatusTopico;
import com.daffidev.alurarest.model.Topico;

import java.time.LocalDateTime;

public record TopicoResponse(
        Long id,
        String titulo,
        String mensaje,
        LocalDateTime fechaCreacion,
        StatusTopico status,
        String autor,
        String curso
) {
    public TopicoResponse(Topico topico) {
        this(
                topico.getId(),
                topico.getTitulo(),
                topico.getMensaje(),
                topico.getFechaCreacion(),
                topico.getStatus(),
                topico.getAutor().getLogin(),
                topico.getCurso().getNombre()
        );
    }
}