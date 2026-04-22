package br.com.jaanalves.gestao_de_vagas.modules.company.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
//Cria o contrutor automaticamnete para os dois atributos passado na classe
@AllArgsConstructor
public class AuthCompanyDTO {

    private String password;
    private String username;
}
