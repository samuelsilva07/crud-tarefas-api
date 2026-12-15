# 📓 CRUD simples de Tarefas

Para iniciar meus estudos no **Spring Boot**, desenvolvi uma API REST simples para criar, listar, atualizar e excluir tarefas. Com este projeto, aprofundei meus estudos em **protocolo HTTP**, obtive experiência com o **ecossistema Java** e aprendi os conceitos básicos para o desenvolvimento de **aplicações back-end**.

## Tecnologias

- Java 21
- Spring Boot 4.2
- Spring Web MVC
- Spring Data JPA / Hibernate
- Jakarta Validation
- Banco de dados H2
- Maven Wrapper
- SpringDoc OpenAPI / Swagger UI

## Pré-requisitos

- JDK 21 instalado e configurado no `JAVA_HOME`
- Git, opcional para clonar o projeto

Não é necessário instalar Maven: o projeto inclui `mvnw` e `mvnw.cmd`.

## Como inicializar

1. Clone o projeto e acesse a pasta:

```bash
git clone <url-do-repositorio>
cd agenda
```

2. Inicie a aplicação no Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

Ou, no Linux/macOS:

```bash
./mvnw spring-boot:run
```

3. Após a inicialização, a API estará disponível em:

```text
http://localhost:8080/tasks
```

A documentação Swagger pode ser acessada em:

```text
http://localhost:8080/swagger-ui.html
```

## Principais endpoints

| Método | Rota | Descrição |
|---|---|---|
| `GET` | `/tasks` | Lista todas as tarefas |
| `GET` | `/tasks/{id}` | Busca uma tarefa pelo ID |
| `POST` | `/tasks` | Cria uma tarefa |
| `PUT` | `/tasks/{id}` | Atualiza uma tarefa |
| `DELETE` | `/tasks/{id}` | Exclui uma tarefa |

Exemplo de corpo JSON para criação ou atualização:

```json
{
  "name": "Estudar Java",
  "description": "Revisar Spring Boot"
}
```

Nesta API, os campos `name` e `description` são obrigatórios. O nome pode ter até 100 caracteres e a descrição até 500.

### Muito obrigado por visitar este repositório! 😀
