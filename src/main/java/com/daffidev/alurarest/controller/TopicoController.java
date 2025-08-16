package com.daffidev.alurarest.controller;

import com.daffidev.alurarest.dto.TopicoRequest;
import com.daffidev.alurarest.dto.TopicoResponse;
import com.daffidev.alurarest.service.TopicoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.util.UriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoService topicoService;

    @PostMapping
    public ResponseEntity<TopicoResponse> crearTopico(
            @RequestBody @Valid TopicoRequest request,
            UriComponentsBuilder uriBuilder) {
        
        TopicoResponse topico = topicoService.crearTopico(request);
        URI uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.id()).toUri();
        return ResponseEntity.created(uri).body(topico);
    }

    @GetMapping
    public ResponseEntity<Page<TopicoResponse>> listarTopicos(
            @PageableDefault(size = 10, sort = "fechaCreacion", direction = Sort.Direction.ASC) Pageable pageable,
            @RequestParam(required = false) String curso,
            @RequestParam(required = false) Integer year) {
        
        Page<TopicoResponse> topicos;
        
        if (curso != null && year != null) {
            topicos = topicoService.listarTopicosPorCursoYYear(curso, year, pageable);
        } else if (curso != null) {
            topicos = topicoService.listarTopicosPorCurso(curso, pageable);
        } else if (year != null) {
            topicos = topicoService.listarTopicosPorYear(year, pageable);
        } else {
            topicos = topicoService.listarTopicos(pageable);
        }
        
        return ResponseEntity.ok(topicos);
    }

    @GetMapping("/{id}")
    public ResponseEntity<TopicoResponse> obtenerTopico(@PathVariable Long id) {
        TopicoResponse topico = topicoService.obtenerTopico(id);
        return ResponseEntity.ok(topico);
    }

    @PutMapping("/{id}")
    public ResponseEntity<TopicoResponse> actualizarTopico(
            @PathVariable Long id,
            @RequestBody @Valid TopicoRequest request) {
        
        TopicoResponse topico = topicoService.actualizarTopico(id, request);
        return ResponseEntity.ok(topico);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarTopico(@PathVariable Long id) {
        topicoService.eliminarTopico(id);
        return ResponseEntity.noContent().build();
    }
}