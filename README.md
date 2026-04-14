API de Chamados - Spring Boot

API REST desenvolvida em Java com Spring Boot para gerenciamento de chamados (tickets), permitindo criação, atualização, listagem e filtro por status.



Funcionalidades

  Criar chamado
 Listar todos os chamados
 Filtrar chamados por status
 Atualizar chamado
 Uso de DTO para separação de camadas



Tecnologias utilizadas

- Java
- Spring Boot
- Spring Data JPA
- PostgreSQL (ou H2, se estiver usando)
- Maven
- Git & GitHub



 Arquitetura

O projeto segue boas práticas de desenvolvimento backend:

Controller → recebe requisições HTTP
Service → contém regras de negócio
Repository → acesso ao banco de dados
DTO → transferência de dados entre camadas


 Estrutura do projeto

com.matheus.chamados
├── controller
├── service
├── repository
├── model
├── dto

---

📡 Endpoints

🔹 Listar chamados

GET /chamados

🔹 Filtrar por status

GET /chamados?status=ABERTO

🔹 Criar chamado

POST /chamados

Body:

{
  "titulo": "Erro no sistema",
  "descricao": "Não está salvando",
  "status": "ABERTO"
}

Atualizar chamado

PUT /chamados/{id}


O que aprendi nesse projeto.

Neste projeto foram aplicados conceitos importantes como:

Separação de responsabilidades (camadas)
Uso de DTO para evitar exposição da entidade
Stream API para transformação de dados
Boas práticas com Spring Boot




Desenvolvido por Matheus Porto.
Entre bugs, cafés e commits, esse projeto saiu do papel.
