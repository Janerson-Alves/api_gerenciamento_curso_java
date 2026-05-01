package br.com.jaanalves.gestao_de_vagas.security;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

// Gerencia a classe de configuração, pegando as configuraçao dentro da classe que vamos criar
@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    // Spring gerencia a classe
    @Autowired
    private SecurityFilter securityFilter;

    @Autowired
    private SecurityCandidateFilter securityCandidateFilter;


    @Bean
    // Gerencia nossas requisição e lança exceção
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        //Desabilita o Spring Security padrão com desligue do csrf, que e uma vulnerabilidade na aplicação WEB
        // Tipo de ataque que consegue enganhar o nosso usuario e realizar as operações
        http.csrf(csrf -> csrf.disable())
                // Permitindo acesso sem autorização para candidate e company
                .authorizeHttpRequests(auth -> {
                    auth.requestMatchers("/candidate/").permitAll()
                            .requestMatchers("/company/").permitAll()
                            .requestMatchers("/company/auth").permitAll()
                            .requestMatchers("/candidate/auth").permitAll();
                    auth.anyRequest().authenticated();
                })
                // Adicionando o filtro para fazer algumas validações com JWT
                // Passando o filtro e uma classe com filtro, como estamosutilizando a autentitação basica
                // vamos usar o segundo argumento.
                .addFilterBefore(securityCandidateFilter, BasicAuthenticationFilter.class)
                .addFilterBefore(securityFilter, BasicAuthenticationFilter.class);
        ;
        return http.build();
    }

    // Criptografando a senha no banco da company, socrescrevendo o metodo dentro da lib com bean
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

}
