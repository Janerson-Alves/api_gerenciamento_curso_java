package br.com.jaanalves.gestao_de_vagas.modules.company.UseCases;

import br.com.jaanalves.gestao_de_vagas.modules.company.dto.AuthCompanyDTO;
import br.com.jaanalves.gestao_de_vagas.modules.company.dto.AuthCompanyResponseDTO;
import br.com.jaanalves.gestao_de_vagas.modules.company.repositories.CompanyRepository;
import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import javax.naming.AuthenticationException;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;

@Service
public class AuthCompanyUseCase {

    // Pegando o token secret do application properties
    @Value("${security.token.seret}")
    private String secretKey;

    // Spring gerencia a classe
    @Autowired
    private CompanyRepository companyRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public AuthCompanyResponseDTO execute(AuthCompanyDTO authCompanyDTO) throws AuthenticationException {
        //Faz a busca da company
        var company = this.companyRepository.findByUsername(authCompanyDTO.getUsername());

        // Caso a company não exista.
        if(company == null){
            throw new UsernameNotFoundException("Username/Password Incorrect");
        }

        // Se existir vamos verificar se a senha sao iguais passando as duas senhas no matches
        var passwordMatches = this.passwordEncoder.matches(authCompanyDTO.getPassword(), company.getPassword());

        // se nao for igual as senhas -> erro
        if(!passwordMatches) {
            throw new AuthenticationException();
        }


        // Expiracao do token em 2 horas
        var expiresIn = Instant.now().plus(Duration.ofHours(2));

        //Tipo de algoritmo para realizar o JSON
        Algorithm algorithm = Algorithm.HMAC256(secretKey);
        // Se for igual -> Gerar Token passando o emissor que vai gerar o token no withIssuer
        var token = JWT.create().withIssuer("javagas")
                // Pega nossa hora atual e acrescenta mais 2 horas para expirar o token
                .withExpiresAt(expiresIn)
                // Dono do token, que e o ID do usuário transformando em string
                .withSubject(company.getId().toString())
                // Criando a role para company
                .withClaim("roles", Arrays.asList("COMPANY"))
                // Algoritmo para criar o token
                .sign(algorithm);

        // Passando o objeto para a saida do response e a expiracao do token
        var authCompanyResponseDTO = AuthCompanyResponseDTO.builder()
                .access_token(token)
                // Converte para milisegundos a expiracao para poder receber
                .expires_in(expiresIn.toEpochMilli())
                .build();

        return authCompanyResponseDTO;
    }
}
