package br.com.jaanalves.gestao_de_vagas.security;

import br.com.jaanalves.gestao_de_vagas.providers.JWTCandidateProvider;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.AutoConfigureOrder;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class SecurityCandidateFilter extends OncePerRequestFilter {

    @Autowired
    private JWTCandidateProvider jwtProvider;

    @Override
    protected void doFilterInternal(
                        HttpServletRequest request,
                        HttpServletResponse response,
                        FilterChain filterChain)
            throws ServletException, IOException {

        //SecurityContextHolder.getContext().setAuthentication(null);
        String header = request.getHeader("Authorization");

        // verifica se a rota passada e do candidate
        if(request.getRequestURI().startsWith("/candidate")) {
            // se o header for diferente de nulo
            if(header != null) {
                // Retorna o token
                var token = this.jwtProvider.validateToken(header);
                // verifica se o token esta nulo e retorna um erro de nao autorizado
                if(token == null) {
                    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                    return;
                }
                // Se estiver ok, ele vai vir o ID do candidato e vamos adicionar.
                request.setAttribute("candidate_id", token.getSubject());
                System.out.println("===== TOKEN ======");
                System.out.println(token);
                // Pega as roles e transforma em uma lista de objetos
                var roles = token.getClaim("roles").asList(Object.class);

                // Acesso alguns metodos que podemos usar quando transformando para o stream
                var grants = roles.stream()
                        .map(
                                // Espera receber uma string de roles.
                                role -> new SimpleGrantedAuthority("ROLE_" + role.toString().toUpperCase())
                        ).toList();

                // Pegando os dados do nosso usuario, passando o token, sem credenciais e retornando
                // uma lista vazia com as rules
                UsernamePasswordAuthenticationToken auth =
                        new UsernamePasswordAuthenticationToken(token.getSubject(), null,
                                grants);
                // Injetando o auth dentro do SpringSecurity para autenticar
                SecurityContextHolder.getContext().setAuthentication(auth);
            }
        }
        // Retorna o request e response
        filterChain.doFilter(request, response);

    }
}
