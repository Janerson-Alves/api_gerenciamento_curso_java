package br.com.jaanalves.gestao_de_vagas.modules.company.controllers;

import br.com.jaanalves.gestao_de_vagas.modules.company.UseCases.CreateCompanyUseCase;
import br.com.jaanalves.gestao_de_vagas.modules.company.entities.CompanyEntity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/company")
public class CompanyController {
    // Spring Boot instancia a classe
    @Autowired
    private CreateCompanyUseCase createCompanyUseCase;

    // Cria o Company passando o objeto e a request do companyEntity
    @PostMapping("/")
    public ResponseEntity<Object> create(@Valid @RequestBody CompanyEntity companyEntity) {
        // Verificar se os parametros estão ok
        try {
            var result = this.createCompanyUseCase.execute(companyEntity);
            return ResponseEntity.ok().body(result);
        // Caso contrario
        } catch (Exception ex) {
            return ResponseEntity.badRequest().body(ex.getMessage());
        }
    }
}
