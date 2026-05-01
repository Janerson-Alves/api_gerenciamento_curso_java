package br.com.jaanalves.gestao_de_vagas.modules.company.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity(name = "job")
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JobEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private String description;
    private String benefits;
    @NotBlank(message = "Esse campo é obrigatorio")
    private String levels;
    //Temos muitos jobs para uma company (Pensar ao contrario)
    @ManyToOne()
    // Chave estrangeira relacionada com a chave primaria, ela precisa existir no entity company
    // caso não exista, ela vai dar um erro
    @JoinColumn(name = "company_id", insertable = false, updatable = false)
    private CompanyEntity companyEntity;
    //Chave estrangeira de relacionamento entre Company e Job
    @Column(name = "company_id", nullable = false)
    private UUID company_id;
    @CreationTimestamp
    private LocalDateTime createdAt;
}
