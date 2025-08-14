package com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.topico;

import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.autor.Autor;
import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.curso.Curso;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

public record DadosCadastroTopico(
        @NotBlank
        String titulo,
        @NotBlank
        String mensagem,

        LocalDateTime dataCriacao,
        @NotBlank
        String status,
        @NotNull
        @Valid
        Autor autor,
        @NotNull
        @Valid
        Curso curso
) {
}
