# 🎬 ScreenFrases - Desafio Frases Aleatórias

API RESTful desenvolvida em **Java com Spring Boot** para gerenciar e sortear frases clássicas de filmes e séries. O projeto conta com CRUD completo, **exclusão lógica (Soft Delete)**, validação de dados, tratamento global de exceções, autenticação com **Spring Security**, documentação interativa via **Swagger/OpenAPI** e **testes unitários**.

🔗 **Aplicação no ar (Front-end):** [Acesse aqui](screenfrases-front-diyzya8te-mateuscastelanis-projects.vercel.app)  
🔗 **Documentação Interativa (Swagger):** [Testar rotas na nuvem](https://screenfrases-api.onrender.com/swagger-ui.html)  
🔗 **Repositório do Front-end:** [ScreenFrases Front-end](mateuscastelanis-projects/screenfrases-front)  
🔗 **API em produção (Render):** `[https://screenfrases-api.onrender.com](https://screenfrases-api.onrender.com)`

---

## 🛠️ Tecnologias Utilizadas

* **Java 17+** & **Spring Boot 3**
* **Spring Data JPA** (consultas derivadas e `@Query` customizadas)
* **Spring Security** (autenticação Stateless via HTTP Basic e criptografia **BCrypt**)
* **Bean Validation** (`jakarta.validation` para validação de DTOs)
* **SpringDoc OpenAPI 3** (Swagger UI)
* **JUnit 5 & Mockito** (testes unitários da camada de serviço)
* **PostgreSQL** (hospedado no **Neon**)
* **Maven** & **Render** (deploy contínuo)

---

## 🏗️ Arquitetura e Boas Práticas

* **Separação em Camadas:** `Controller` → `Service` → `Repository` → `Model` / `DTO` (Java Records).
* **Exclusão Lógica (Soft Delete):** Registros deletados têm o atributo `ativo` alterado para `false`, preservando o histórico no banco sem exibi-los nas consultas.
* **Validação e Tratamento Global de Erros:** Uso de `@Valid` nos DTOs e `@RestControllerAdvice` (`TratadorDeErros`) para devolver respostas padronizadas (`400 Bad Request` com lista de campos inválidos e `404 Not Found` para IDs inexistentes).
* **Segurança por Variáveis de Ambiente:** Rotas de leitura (`GET`) e Swagger são públicos; rotas de escrita (`POST`, `PUT`, `DELETE`) e validação (`/auth/validar`) exigem autenticação com credenciais injetadas via variáveis de ambiente.
* **Testes Automatizados:** Cobertura unitária no `FraseServiceTest` validando atualização com sucesso, lançamento de `EntityNotFoundException` para ID inexistente e garantia de exclusão lógica sem remoção física do banco.

---

## 📡 Endpoints da API

| Método | Rota | Acesso | Descrição | Status de Sucesso |
| :--- | :--- | :--- | :--- | :--- |
| `GET` | `/series/frases` | Público | Retorna uma frase aleatória ativa | `200 OK` |
| `GET` | `/series/frases/todas` | Público | Lista todas as frases ativas cadastradas | `200 OK` |
| `GET` | `/auth/validar` | Autenticado | Valida as credenciais do administrador | `200 OK` |
| `POST` | `/series/frases` | Autenticado | Cadastra uma nova frase validada | `201 Created` |
| `PUT` | `/series/frases/{id}` | Autenticado | Atualiza os dados de uma frase existente | `200 OK` |
| `DELETE` | `/series/frases/{id}` | Autenticado | Realiza a exclusão lógica (`ativo = false`) | `204 No Content` |

### Exemplo de Payload (`POST` / `PUT`)

```json
{
  "titulo": "O Padrinho",
  "frase": "Vou fazer-lhe uma oferta que ele não pode recusar.",
  "personagem": "Don Vito Corleone",
  "poster": "https://image.tmdb.org/t/p/w500/link-do-poster.jpg"
}
```

---

## 🚀 Como executar localmente

1. Clone o repositório:
   ```bash
   git clone https://github.com/Mateuscastelani/desafio-frases-aleatorias.git
   ```

2. Configure as variáveis de ambiente do PostgreSQL e do administrador no `application.properties` (ou na sua IDE):
   ```properties
   DB_HOST=seu-host
   DB_NAME=seu-banco
   DB_USER=seu-usuario
   DB_PASSWORD=sua-senha
   ADMIN_USER=admin
   ADMIN_PASSWORD=sua-senha-admin
   ```

3. Execute a aplicação:
   ```bash
   ./mvnw spring-boot:run
   ```

4. Acesse a documentação interativa em `http://localhost:8080/swagger-ui.html`.

### 🧪 Executando os testes

```bash
./mvnw test
```

---

## 👨‍💻 Autor

Desenvolvido por **Mateus Castelani**.