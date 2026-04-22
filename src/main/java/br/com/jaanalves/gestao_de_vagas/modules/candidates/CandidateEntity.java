package br.com.jaanalves.gestao_de_vagas.modules.candidates;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;


@Data
// Nome da tabela que vamos clocar como referencia a uma tabela
@Entity(name = "candidate")
// Classe que determina as informações de um Candidato.
public class CandidateEntity {

    @Id
    // Inseri um ID automaticamente toda vez que for adicionado um dado na tabela
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String name;

    @NotBlank
    // So faz a operação caso o username não estiver espaço
    @Pattern(regexp = "\\S+", message = "O campo [username] não deve ter espaços")
    private String username;
    //Verifica se o email e valido
    @Email(message = "O campo [email] deve conter um e-mail válido")
    private String email;
    //A senha precisa ter no minimo 10 caracteres e no maximo 100
    @Length(min = 10, max=100, message = "a SENHA deve conter entre (10) e (100) caracteres")
    private String password;
    private String description;
    private String curriculum;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
