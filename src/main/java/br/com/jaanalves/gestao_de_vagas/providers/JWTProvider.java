package br.com.jaanalves.gestao_de_vagas.providers;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JWTProvider {

    // Pegando o token secret do application properties
    @Value("${security.token.seret}")
    private String secretKey;

    public String validateToken(String token) {
        // Pega somente o valor do tonek
        token = token.replace("Bearer ", "");
        // Algoritmo para gerar o token
        Algorithm algoritm = Algorithm.HMAC256(secretKey);

        // Verifica o Token passado
        try{
            var subject = JWT.require(algoritm)
                    .build()
                    .verify(token)
                    .getSubject();
            return subject;
        } catch (JWTVerificationException ex) {
            ex.printStackTrace();
            return "";

        }

    }
}
