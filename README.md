 API de Chamados

 API REST desenvolvida com Java e Spring Boot para gerenciamento de chamados.

 Funcionalidades

 Criar chamado
 Listar chamados
 Atualizar chamado
 Deletar chamado

 Tecnologias utilizadas

 Java
 Spring Boot
 Spring Data JPA
 Banco de dados H2

 Endpoints

 Criar chamado
 POST /chamados

 Listar chamados
 GET /chamados

 Atualizar chamado
 PUT /chamados/{id}

 Deletar chamado
 DELETE /chamados/{id}

 Exemplo de requisição (POST)

```json
{
  "titulo": "Erro no sistema",
  "descricao": "Tela não carrega"
}
