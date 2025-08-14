package com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.curso;

public record DadosCurso(Long id, String nome, String categoriaCurso) {

    public DadosCurso(Curso curso){
        this(curso.getId(), curso.getNome(), curso.getCategoria());
    }
}
