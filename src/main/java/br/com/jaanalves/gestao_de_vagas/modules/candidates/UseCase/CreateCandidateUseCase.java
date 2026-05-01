package br.com.jaanalves.gestao_de_vagas.modules.candidates.UseCase;

import br.com.jaanalves.gestao_de_vagas.exceptions.UserFoundException;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.CandidateEntity;
import br.com.jaanalves.gestao_de_vagas.modules.candidates.CandidateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateCandidateUseCase {
    //Spring fica responsavel por instanciar
    @Autowired
    private CandidateRepository candidateRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public CandidateEntity execute(CandidateEntity candidateEntity) {
        this.candidateRepository
                .findByusernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail())
                .ifPresent((user) -> {
                    throw new UserFoundException();
                });

        // Criptografando a senha e passando para o banco usando o PasswordEncoder
        var password = passwordEncoder.encode(candidateEntity.getPassword());
        candidateEntity.setPassword(password);

        return this.candidateRepository.save(candidateEntity);
    }

}
