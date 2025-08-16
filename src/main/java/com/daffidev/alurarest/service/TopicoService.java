package com.daffidev.alurarest.service;

import com.daffidev.alurarest.dto.TopicoRequest;
import com.daffidev.alurarest.dto.TopicoResponse;
import com.daffidev.alurarest.model.Curso;
import com.daffidev.alurarest.model.Topico;
import com.daffidev.alurarest.model.Usuario;
import com.daffidev.alurarest.repository.CursoRepository;
import com.daffidev.alurarest.repository.TopicoRepository;
import com.daffidev.alurarest.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
public class TopicoService {

    @Autowired
    private TopicoRepository topicoRepository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private CursoRepository cursoRepository;

    public TopicoResponse crearTopico(TopicoRequest request) {
        if (topicoRepository.existsByTituloAndMensaje(request.titulo(), request.mensaje())) {
            throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje");
        }

        Usuario autor = usuarioRepository.findById(request.autorId())
                .orElseThrow(() -> new IllegalArgumentException("Autor no encontrado"));

        Curso curso = cursoRepository.findById(request.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        Topico topico = new Topico(request.titulo(), request.mensaje(), autor, curso);
        topicoRepository.save(topico);

        return new TopicoResponse(topico);
    }

    public Page<TopicoResponse> listarTopicos(Pageable pageable) {
        return topicoRepository.findAll(pageable)
                .map(TopicoResponse::new);
    }

    public Page<TopicoResponse> listarTopicosPorCurso(String nombreCurso, Pageable pageable) {
        return topicoRepository.findByCursoNombre(nombreCurso, pageable)
                .map(TopicoResponse::new);
    }

    public Page<TopicoResponse> listarTopicosPorYear(int year, Pageable pageable) {
        return topicoRepository.findByYear(year, pageable)
                .map(TopicoResponse::new);
    }

    public Page<TopicoResponse> listarTopicosPorCursoYYear(String nombreCurso, int year, Pageable pageable) {
        return topicoRepository.findByCursoNombreAndYear(nombreCurso, year, pageable)
                .map(TopicoResponse::new);
    }

    public TopicoResponse obtenerTopico(Long id) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));
        return new TopicoResponse(topico);
    }

    public TopicoResponse actualizarTopico(Long id, TopicoRequest request) {
        Topico topico = topicoRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Tópico no encontrado"));

        if (!topico.getTitulo().equals(request.titulo()) || !topico.getMensaje().equals(request.mensaje())) {
            if (topicoRepository.existsByTituloAndMensaje(request.titulo(), request.mensaje())) {
                throw new IllegalArgumentException("Ya existe un tópico con el mismo título y mensaje");
            }
        }

        Curso curso = cursoRepository.findById(request.cursoId())
                .orElseThrow(() -> new IllegalArgumentException("Curso no encontrado"));

        topico.actualizar(request.titulo(), request.mensaje(), curso);
        topicoRepository.save(topico);

        return new TopicoResponse(topico);
    }

    public void eliminarTopico(Long id) {
        if (!topicoRepository.existsById(id)) {
            throw new IllegalArgumentException("Tópico no encontrado");
        }
        topicoRepository.deleteById(id);
    }
}