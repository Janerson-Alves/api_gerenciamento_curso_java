package br.com.jaanalves.gestao_de_vagas.modules.candidates.controllers;

import br.com.jaanalves.gestao_de_vagas.modules.candidates.UseCase.AuthCandidateUseCase;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.dto.AuthCandidateRequestDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/candidate")
public class AuthCandidateController {

    // Spring vai gerenciar a classe
    @Autowired
    private AuthCandidateUseCase authCandidateUseCase;

    // Post de Autorizacao que retorna um objeto token
    @PostMapping("/auth")
    public ResponseEntity<Object> auth(@RequestBody AuthCandidateRequestDTO authCandidateRequestDTO) {

        // Verifica se o candidato existe atraves do tiken
        try {
            // Recuperando o Token
            var token = this.authCandidateUseCase.execute(authCandidateRequestDTO);
            // Retorna status ok com token
            return ResponseEntity.ok().body(token);
        // Caso nao exista o candidato pelo token.
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());

        }
    }
}
