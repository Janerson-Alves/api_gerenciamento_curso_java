package br.com.jaanalves.gestao_de_vagas.modules.candidates.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class AuthCandidateReponseDTO {

    private String acess_token;
    private Long expires_in;
}
