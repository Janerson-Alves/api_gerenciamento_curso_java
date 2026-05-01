package br.com.jaanalves.gestao_de_vagas.providers;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class JWTCandidateProvider {

    @Value("${security.token.seret.candidate}")
    private String secretKey;

    public DecodedJWT validateToken(String token) {
        // Pega o valor do token do LOG
        token = token.replace("Bearer ", "");

        // Algoritmo para pegar a secretKey do application.properties
        Algorithm algorithm = Algorithm.HMAC256(secretKey);

        // Verifica se o token existe e nao esta expirado
        try {
            // Retornar o nosso Token
            var tokenDecoded = JWT.require(algorithm)
                    .build()
                    .verify(token);
            return tokenDecoded;
        // Caso estiver expirado e nao existir sem retornar nada.
        } catch (JWTVerificationException e) {
            e.printStackTrace();
            return null;
        }
    }
}
