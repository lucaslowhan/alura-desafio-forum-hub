package com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.repository;

import com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain.topico.Topico;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long> {
}
