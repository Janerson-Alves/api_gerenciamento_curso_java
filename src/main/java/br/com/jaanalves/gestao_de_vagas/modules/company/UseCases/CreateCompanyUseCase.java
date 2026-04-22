package br.com.jaanalves.gestao_de_vagas.modules.company.UseCases;

import br.com.jaanalves.gestao_de_vagas.exceptions.UserFoundException;
import br.com.jaanalves.gestao_de_vagas.modules.company.entities.CompanyEntity;
import br.com.jaanalves.gestao_de_vagas.modules.company.repositories.CompanyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class CreateCompanyUseCase {

    @Autowired
    private CompanyRepository companyRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;

    public CompanyEntity execute(CompanyEntity companyEntity) {
        // Verificar se o usuario e email ja existe do company
        this.companyRepository
                .findByUsernameOrEmail(companyEntity.getUsername(), companyEntity.getEmail())
                .ifPresent((user) -> {
                    throw new UserFoundException();
                });

        // Passando a criptografia para a senha usando o metodo criado dentro da SecurityConfig de criptografia
        var password = passwordEncoder.encode(companyEntity.getPassword());
        companyEntity.setPassword(password);


        // se nao existir ele cadastra e retorna o company
        return this.companyRepository.save(companyEntity);
    }
}
