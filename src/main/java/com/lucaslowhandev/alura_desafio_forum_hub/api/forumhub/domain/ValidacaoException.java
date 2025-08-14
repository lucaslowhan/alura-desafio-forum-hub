package com.lucaslowhandev.alura_desafio_forum_hub.api.forumhub.domain;

public class ValidacaoException extends RuntimeException{
    public ValidacaoException(String mensagem){
        super(mensagem);
    }
}
