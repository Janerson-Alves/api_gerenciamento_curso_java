# 🎓 API Gestão de Cursos

Este projeto, inicialmente concebido como um desafio de aprendizado da Rocketseat, foi expandido e aprimorado para servir como um estudo aprofundado em Java e Spring Boot. Meu objetivo principal foi consolidar e aplicar melhores práticas de arquitetura de software, persistência de dados e construção de APIs REST robustas, com foco em escalabilidade, manutenibilidade e resiliência.

Ele representa uma oportunidade para demonstrar a capacidade de transformar um requisito inicial em uma solução bem-estruturada, considerando não apenas a funcionalidade, mas também a qualidade do código, a separação de responsabilidades e a preparação para futuras evoluções.

## 🧠 Conceitos e Práticas Aplicadas

Na construção desta aplicação, foram aplicados e justificados conceitos fundamentais de desenvolvimento backend, refletindo decisões técnicas conscientes:

*   **Arquitetura em Camadas**: A organização do código em Controllers, UseCases, Repositories e Entities foi uma decisão estratégica para promover a separação de responsabilidades, facilitar a manutenção e a testabilidade unitária e de integração, além de garantir a flexibilidade para futuras alterações sem impactar todo o sistema.
*   **Injeção de Dependência**: Utilização extensiva do ecossistema Spring para gerenciar o ciclo de vida dos objetos e suas dependências. Esta abordagem reduz o acoplamento entre os componentes, tornando o código mais modular, fácil de testar e de estender.
*   **Tratamento Global de Exceções**: A implementação de um `ExceptionHandlerController` centralizado foi crucial para garantir uma experiência de usuário consistente e segura. Ele permite capturar exceções específicas (como `UserFoundException` para validações de negócio) e retornar mensagens padronizadas com os códigos HTTP apropriados, evitando a exposição de detalhes internos da aplicação e melhorando a segurança.
*   **Persistência com JPA/Hibernate**: A escolha do JPA com Hibernate para o mapeamento objeto-relacional com o banco de dados PostgreSQL foi motivada pela produtividade e abstração que oferece. Permite focar na lógica de negócio, enquanto o framework gerencia as operações de CRUD, otimizando o acesso a dados e reduzindo o *boilerplate code*.
*   **Containerização com Docker**: O uso de Docker para isolar o ambiente de banco de dados (PostgreSQL) garante a reprodutibilidade do ambiente de desenvolvimento e produção. Facilita o setup do projeto, eliminando problemas de compatibilidade e agilizando o processo de integração contínua e *deploy*.

## 📂 Guia de Classes e Responsabilidades: Uma Visão Detalhada da Arquitetura

Abaixo, detalho o papel de cada componente principal, evidenciando a separação de responsabilidades e o fluxo de dados na aplicação:

### 1. Módulo de Domínio e Dados

*   **CursosEntity**: Representa a entidade de domínio Curso, mapeada para a tabela correspondente no banco de dados. Sua responsabilidade é definir a estrutura dos dados e as regras de persistência.
*   **CursosRepository**: Interface que estende `JpaRepository`, responsável por gerenciar as operações de CRUD (Create, Read, Update, Delete) no banco de dados para a entidade Curso. Abstrai a complexidade das interações com o SGBD.

### 2. Casos de Uso (Regras de Negócio e Orquestração)

*   **CreateCursoUseCase**: Encapsula a lógica de negócio para a criação de um novo curso, incluindo validações e a orquestração da persistência. Garante que as regras de negócio sejam aplicadas antes da gravação dos dados.
*   **ListaCursoUseCase**: Responsável por gerenciar a recuperação da lista de cursos cadastrados, podendo incluir lógicas de paginação, filtragem ou ordenação, se necessário.
*   **UpdateCursoUseCase**: Contém a lógica para a modificação de dados de cursos existentes, assegurando a integridade dos dados e a aplicação de regras de negócio durante a atualização.
*   **DeleteCursoUseCase**: Responsável pela remoção segura de registros de cursos, implementando verificações para evitar exclusões acidentais ou inconsistências de dados.

### 3. Comunicação (API e Contratos)

*   **CursosController**: Atua como a camada de entrada da API, definindo os *endpoints* REST e recebendo as requisições do usuário. Sua principal responsabilidade é delegar as operações aos *UseCases* apropriados e retornar as respostas HTTP.
*   **UpdateCursoRequestDTO**: Objeto de Transferência de Dados (DTO) que define o contrato para as requisições de atualização de cursos. Ele filtra apenas os dados necessários, promovendo a segurança e a clareza da API.
*   **ExceptionHandlerController**: Componente global para captura e tratamento de exceções. Ele intercepta falhas (como `UserFoundException` ou outras exceções de validação) e as traduz em respostas HTTP padronizadas e amigáveis ao cliente, melhorando a robustez e a usabilidade da API.

## 🛠️ Tecnologias Utilizadas e Justificativas

*   **Java 17**: Escolhido pela sua estabilidade, performance e vasta comunidade, além de ser a versão LTS (Long Term Support) mais recente, garantindo suporte e atualizações contínuas.
*   **Spring Boot 3**: Framework que acelera o desenvolvimento de aplicações Java, com sua abordagem "convenção sobre configuração". A versão 3 traz melhorias de performance e compatibilidade com as últimas especificações do Java.
*   **Spring Data JPA**: Simplifica a implementação da camada de persistência, reduzindo a necessidade de código *boilerplate* e permitindo focar na modelagem de dados.
*   **PostgreSQL**: Banco de dados relacional robusto, escalável e de código aberto, ideal para aplicações que exigem alta confiabilidade e integridade de dados.
*   **Docker**: Ferramenta essencial para containerização, garantindo que o ambiente de desenvolvimento seja idêntico ao de produção, facilitando o *deploy* e a gestão de dependências.
*   **Maven**: Ferramenta de automação de *build* e gerenciamento de dependências, padronizando o processo de construção do projeto.

## 🚀 Como Executar o Projeto

Para configurar e executar o projeto localmente, siga os passos abaixo:

1.  **Configuração do Banco de Dados com Docker**: Certifique-se de ter o Docker instalado. Navegue até a raiz do projeto e execute o comando para subir o *container* do PostgreSQL:

    ```bash
    docker-compose up -d
    ```

    Esta abordagem garante um ambiente de banco de dados isolado e consistente, eliminando conflitos de versão e dependências locais.

2.  **Execução da Aplicação**: Com o banco de dados em execução, você pode iniciar a aplicação Spring Boot via sua IDE preferida ou pelo terminal:

    ```bash
    ./mvnw spring-boot:run
    ```

    O Maven Wrapper (`mvnw`) assegura que a versão correta do Maven seja utilizada, garantindo a portabilidade da *build*.

## 💡 Desafios e Próximos Passos

Durante o desenvolvimento, um dos desafios foi garantir um tratamento de exceções eficaz e amigável, que não expusesse detalhes internos da aplicação. A solução com `ExceptionHandlerController` demonstrou ser robusta para este propósito.

Para futuras iterações, considero as seguintes melhorias:

*   **Implementação de Testes (Unitários e de Integração)**: Essencial para garantir a qualidade do código, a robustez das regras de negócio e a estabilidade da API.
*   **Documentação OpenAPI (Swagger)**: Gerar automaticamente a documentação da API para facilitar o consumo por parte de outros desenvolvedores.
*   **Autenticação e Autorização**: Adicionar mecanismos de segurança (e.g., JWT) para proteger os *endpoints* da API.
*   **CI/CD**: Configurar um *pipeline* de Integração Contínua e Entrega Contínua para automatizar o *build*, teste e *deploy* da aplicação.
*   **Métricas e Monitoramento**: Integrar ferramentas para monitorar a performance e a saúde da aplicação em produção.

---

Desenvolvido por Janerson Alves como um projeto de portfólio, demonstrando proficiência em desenvolvimento backend Java/Spring Boot e aplicação de princípios de engenharia de software
