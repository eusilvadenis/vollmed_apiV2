🏥 VollMed API – Clínica Médica (V2)
📌 Descrição

API REST que simula o backend de uma clínica médica, desenvolvida com Spring Boot, focada em boas práticas, segurança, validações, testes automatizados e documentação.
Esta é uma versão aprimorada (V2) de um projeto anterior, com melhorias significativas em arquitetura e funcionalidades.

🚀 Funcionalidades

Cadastro e gerenciamento de médicos, pacientes e consultas

Agendamento e cancelamento de consultas com regras de negócio

Autenticação e autorização com JWT

Validações de dados e regras de domínio

Documentação automática da API com Swagger / OpenAPI

Testes automatizados com JUnit e Mockito

🛠️ Tecnologias utilizadas

Java 17+

Spring Boot

Spring Data JPA

Spring Security

MySQL

JWT (JSON Web Token)

Maven

JUnit 5 / Mockito

Swagger (Springdoc OpenAPI)

⚙️ Como executar o projeto localmente
Pré-requisitos

Java 17 ou superior

Maven

MySQL

Git

1️⃣ Clone o repositório
git clone https://github.com/eusilvadenis/vollmed_apiV2.git
cd vollmed_apiV2

2️⃣ Configure as variáveis de ambiente

O projeto utiliza variáveis de ambiente para evitar o versionamento de dados sensíveis.

Exemplo:

DATABASE_URL=jdbc:mysql://localhost:3306/vollmed_api
DATABASE_USER=seu_usuario
DATABASE_PASSWORD=sua_senha
JWT_SECRET=sua_chave_secreta

3️⃣ Execute a aplicação
mvn spring-boot:run


A API estará disponível em:

http://localhost:8080

📄 Documentação da API

Após iniciar o projeto, acesse:

http://localhost:8080/swagger-ui.html

🧪 Testes

Para executar os testes automatizados:

mvn test

📌 Observações

Projeto desenvolvido para fins de estudo e prática de backend

Não possui deploy em produção

Foco em código limpo, organização e boas práticas

