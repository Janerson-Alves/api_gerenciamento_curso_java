package br.com.jaanalves.gestao_de_vagas.security;

import br.com.jaanalves.gestao_de_vagas.providers.JWTProvider;
import com.auth0.jwt.JWT;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.Collections;

@Component
public class SecurityFilter extends OncePerRequestFilter {
    //Spring gerencia a classe
    @Autowired
    private JWTProvider jwtProvider;


    // Request: tudo que estiver vindo da requisição a gente recebe
    // Response: Tudo que quisermos mandar para outras camadas
    // FilterChain: Algumas configurações que podemos ter
    @Override
    protected void doFilterInternal(HttpServletRequest request,
                                    HttpServletResponse response,
                                    FilterChain filterChain)
            throws ServletException, IOException {
        // Removendo sujeira passando por padrão nulo caso tenha algo.
        SecurityContextHolder.getContext().setAuthentication(null);
        // Pegando a informação do authorization
        String header = request.getHeader("Authorization");

        // Verificando se está OK
        System.out.println(header);

        // verificando se o header passado está diferente de nulo
        // se for uma rota que possui de autentitação
        if(header != null) {
            // Pega o valor do token
            var subjectToken = this.jwtProvider.validateToken(header);
            // verifica se o token passado está vazio
            if(subjectToken.isEmpty()) {
                // Retorna o status code de não autorizado
                response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
                return;
            }
            //Inserindo dados no request do company id que vai receber o subject token retornando o id da conta
            // por causa do Subject que usamos no JWTProviders que vai retornar o id da company
            request.setAttribute("company_id", subjectToken);

            // Pegando os dados do nosso usuario, passando o token, sem credenciais e retornando uma lista vazia com as rules
            UsernamePasswordAuthenticationToken auth =
                    new UsernamePasswordAuthenticationToken(subjectToken, null, Collections.emptyList());
            // Injetando o auth dentro do SpringSecurity para autenticar
            SecurityContextHolder.getContext().setAuthentication(auth);
        }

        // Filtro para a rota
        // Se for uma rota sem autentitação, ele passa direto.
        filterChain.doFilter(request, response);
    }
}
