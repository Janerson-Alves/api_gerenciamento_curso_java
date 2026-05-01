package br.com.jaanalves.gestao_de_vagas.modules.company.controllers;

import br.com.jaanalves.gestao_de_vagas.modules.company.UseCases.CreateJobUseCase;
import br.com.jaanalves.gestao_de_vagas.modules.company.dto.CreateJobDTO;
import br.com.jaanalves.gestao_de_vagas.modules.company.entities.JobEntity;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/company/job")
public class JobController {
    //Spring instancia e gerencia a classe
    @Autowired
    private CreateJobUseCase createJobUseCase;


    // Executa a entidade para receber os valores e passar para o usecase para salvar no banco
    @PostMapping("/")
    // Passando a ROLE COMPANY que so a company pode acessar
    @PreAuthorize("hasRole('COMPANY')")
    public JobEntity create(@Valid @RequestBody CreateJobDTO createJobDTO, HttpServletRequest request) {
        //Recebendo o company_id da requests recuperando o getAttribute
        var companyId = request.getAttribute("company_id");

        // Criando uma instancia de JobEntity
        var jobEntity = JobEntity.builder()
                        .benefits(createJobDTO.getBenefits())
                // Convertendo o company ID de var para String e de String para UUID
                        .company_id(UUID.fromString(companyId.toString()))
                        .description(createJobDTO.getDescription())
                        .levels(createJobDTO.getLevel())
                        .build();

        return this.createJobUseCase.execute(jobEntity);
    }
}
