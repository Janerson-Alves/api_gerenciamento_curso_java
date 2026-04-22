package br.com.jaanalves.gestao_de_vagas.modules.company.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "company")
public class CompanyEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    //So faz a operacao se o username nao existir espaços
    @Pattern(regexp = "\\S+", message = "O campo [username] não deve conter espaços")
    private String username;
    //Verifica se o email e valido
    @Email(message = "O campo [emai] deve conter um e-mail valido")
    private String email;
    //So deixa cadastrar senhas com no minimo 10 e maximo 100 caracteres
    @Length(min = 10, max = 100, message = "A senha deve conter entre (10) e (100) caracteres")
    private String password;
    private String website;
    private String name;
    private String description;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
