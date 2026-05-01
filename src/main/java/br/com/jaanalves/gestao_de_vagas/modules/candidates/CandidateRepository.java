package br.com.jaanalves.gestao_de_vagas.modules.candidates;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CandidateRepository extends JpaRepository<CandidateEntity, UUID> {
    // faz a busca pelo Username e Email
    Optional<CandidateEntity> findByusernameOrEmail(String username, String email);
    Optional<CandidateEntity> findByUsername(String username);

}
