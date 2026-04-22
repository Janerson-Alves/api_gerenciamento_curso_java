package br.com.jaanalves.gestao_de_vagas.modules.company.repositories;

import br.com.jaanalves.gestao_de_vagas.modules.company.entities.JobEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface JobRepository extends JpaRepository<JobEntity, UUID> {

}
