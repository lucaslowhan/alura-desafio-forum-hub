package com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.controller;

import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.curso.Curso;
import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.curso.DadosCurso;
import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.repository.CursoRepository;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cursos")
@SecurityRequirement(name = "bearer-key")
public class CursoController {

    @Autowired
    private CursoRepository cursoRepository;

    @GetMapping("/{id}")
    public ResponseEntity buscarAutor(@PathVariable Long id){
        var curso = cursoRepository.getReferenceById(id);
        return ResponseEntity.ok(new DadosCurso(curso));
    }

    @GetMapping
    public ResponseEntity<Page<DadosCurso>> listarCursos(@PageableDefault(sort = {"nome"})Pageable pageable){
        var pagina = cursoRepository.findAll(pageable).map(DadosCurso::new);
        return ResponseEntity.ok(pagina);
    }

    @PostMapping
    public Curso cadastrar(@RequestBody @Valid Curso curso){
        return cursoRepository.save(curso);
    }

    @PutMapping
    public Curso editar(@RequestBody @Valid Curso curso){
        return cursoRepository.save(curso);
    }

    @DeleteMapping("/{id}")
    @Transactional
    public void remover(@PathVariable Long id){
        cursoRepository.deleteById(id);
    }
}
