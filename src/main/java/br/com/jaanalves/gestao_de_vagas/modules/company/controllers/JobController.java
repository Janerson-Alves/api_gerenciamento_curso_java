package br.com.jaanalves.gestao_de_vagas.modules.company.controllers;

import br.com.jaanalves.gestao_de_vagas.modules.company.UseCases.CreateJobUseCase;
import br.com.jaanalves.gestao_de_vagas.modules.company.entities.JobEntity;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/job")
public class JobController {
    //Spring instancia e gerencia a classe
    @Autowired
    private CreateJobUseCase createJobUseCase;

    // Executa a entidade para receber os valores e passar para o usecase para salvar no banco
    @PostMapping("/")
    public JobEntity create(@Valid @RequestBody JobEntity jobEntity) {
        return this.createJobUseCase.execute(jobEntity);
    }
}
