package br.com.jaanalves.gestao_de_vagas.modules.candidates.UseCase;

import br.com.jaanalves.gestao_de_vagas.modules.candidates.CandidateRepository;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.dto.ProfileCandidateResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class ProfileCandidateUseCase {
    // Spring gerencia a classe
    @Autowired
    // atributo para pegas as informacoes na nossa base de dados do candidato atraves do ID
    private CandidateRepository candidateRepository;

    public ProfileCandidateResponseDTO execute(UUID idCandidate){
        var candidate = this.candidateRepository.findById(idCandidate)
                .orElseThrow(() -> {
                    throw new UsernameNotFoundException("User not found");
                });

        var candidateDTO = ProfileCandidateResponseDTO.builder()
                .description(candidate.getDescription())
                .username(candidate.getUsername())
                .email(candidate.getEmail())
                .name(candidate.getName())
                .id(candidate.getId())
                .build();

        return candidateDTO;

    }
}
