package br.com.jaanalves.gestao_de_vagas.modules.candidates.UseCase;

import br.com.jaanalves.gestao_de_vagas.exceptions.UserFoundException;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.CandidateEntity;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CreateCandidateUseCase {
    //Spring fica responsavel por instanciar
    @Autowired
    private CandidateRepository candidateRepository;

    public CandidateEntity execute(CandidateEntity candidateEntity) {
        this.candidateRepository
                .findByusernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail())
                .ifPresent((user) -> {
                    throw new UserFoundException();
                });

        return this.candidateRepository.save(candidateEntity);
    }

}
