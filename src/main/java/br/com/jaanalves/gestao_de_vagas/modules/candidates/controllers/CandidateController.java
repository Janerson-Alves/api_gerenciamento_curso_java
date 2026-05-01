package br.com.jaanalves.gestao_de_vagas.modules.candidates.controllers;

import br.com.jaanalves.gestao_de_vagas.exceptions.UserFoundException;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.CandidateEntity;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.UseCase.CreateCandidateUseCase;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.UseCase.ProfileCandidateUseCase;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/candidate")
public class CandidateController {

    // spring fica responsavel por instanciar
    @Autowired
    private CreateCandidateUseCase createCandidateUseCase;

    @Autowired
    private ProfileCandidateUseCase profileCandidateUseCase;

    @PostMapping("/")
    public ResponseEntity<Object> create(@Valid @RequestBody CandidateEntity candidateEntity) {
        try{
            var result = this.createCandidateUseCase.execute(candidateEntity);
            return ResponseEntity.ok().body(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
    // Rota para buscar as informacoes do usuario
    @GetMapping("/")
    @PreAuthorize("hasRole('CANDIDATE')")
    public ResponseEntity<Object> get(HttpServletRequest request) {
        // Pega a informacao do id_candidate na saida da requisição
        var idCandidate = request.getAttribute("candidate_id");

        try {
            // Recuperando o nosso token
            var profile = this.profileCandidateUseCase
                    .execute(UUID.fromString(idCandidate.toString()));
            return ResponseEntity.ok().body(profile);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }

    }
}
