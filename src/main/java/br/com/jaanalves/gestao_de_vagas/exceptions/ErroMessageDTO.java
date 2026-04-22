package br.com.jaanalves.gestao_de_vagas.exceptions;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ErroMessageDTO {

    private String message;
    private String field;
}
