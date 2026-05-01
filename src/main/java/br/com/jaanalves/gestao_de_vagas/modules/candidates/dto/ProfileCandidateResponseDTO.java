package br.com.jaanalves.gestao_de_vagas.modules.candidates.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
// Classe que vai retornar somente o que precisamos do candidato
public class ProfileCandidateResponseDTO {
    // Atributos a serem retornados
    private String description;
    private String username;
    private String email;
    private UUID id;
    private String name;
}
