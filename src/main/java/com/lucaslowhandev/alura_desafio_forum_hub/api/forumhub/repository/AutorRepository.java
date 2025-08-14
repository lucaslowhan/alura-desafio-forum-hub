package com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.repository;

import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.autor.Autor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AutorRepository extends JpaRepository<Autor,Long> {
}
