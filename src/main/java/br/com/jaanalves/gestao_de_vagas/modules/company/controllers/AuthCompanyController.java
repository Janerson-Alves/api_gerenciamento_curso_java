package br.com.jaanalves.gestao_de_vagas.modules.company.controllers;

import br.com.jaanalves.gestao_de_vagas.modules.company.UseCases.AuthCompanyUseCase;
import br.com.jaanalves.gestao_de_vagas.modules.company.dto.AuthCompanyDTO;
import org.apache.coyote.Response;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.naming.AuthenticationException;

@RestController
@RequestMapping("/auth")
public class AuthCompanyController {

    // Sprng vai gerenciar a classe
    @Autowired
    private AuthCompanyUseCase authCompanyUseCase;

    // Tratamento para autenticar o company
    @PostMapping("/company")
    public ResponseEntity<Object> create(@RequestBody AuthCompanyDTO authCompanyDTO) throws AuthenticationException{
        // Verifica se usuario e a senha está correta para autenticar
        try {
            var result = this.authCompanyUseCase.execute(authCompanyDTO);
            return ResponseEntity.ok().body(result);
        // Caso contrario, ele dar uma exceção de não autorizado
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }


    }
}
