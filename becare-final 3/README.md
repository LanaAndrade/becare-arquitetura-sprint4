# BeCare API – Sprint 4: SOA e WebServices

> **Módulo social e gamificado** do app Care Plus, com **autenticação JWT stateless**, interfaces de serviço (DIP/SOLID), Swagger completo e testes automatizados.

## 👥 Grupo

| Nome | RM |
|---|---|
| Caio Freitas | RM553190 |
| Caio Hideki | RM553630 |
| Jorge Booz | RM552700 |
| Mateus Tibão | RM553267 |
| Lana Andrade | RM552596 |

---

## 📋 Descrição

**BeCare** é uma API REST Spring Boot que permite a beneficiários da Care Plus:
- Publicar microações saudáveis alinhadas aos **7 Pilares de Bem-Estar**
- Acumular **insígnias/badges** por conquistas
- Participar de **desafios colaborativos**
- Receber **relatórios semanais** personalizados

**Sprint 4** adiciona:
- ✅ Autenticação/autorização com **Spring Security + JWT**
- ✅ Senhas criptografadas com **BCryptPasswordEncoder**
- ✅ Configuração **stateless** (sem sessão)
- ✅ Filtro JWT interceptando todas as requisições
- ✅ **Interfaces de serviço** (IUserService, IAuthService, IPostService…) aplicando DIP/SOLID
- ✅ Controllers injetam interfaces, não implementações concretas
- ✅ **Swagger UI** com `@ApiResponse` documentando todos os status codes (200/201/400/401/404)
- ✅ `@Schema` com exemplos em todos os DTOs de request e response
- ✅ Testes unitários com **Mockito** (UserService, AuthService, JwtService)
- ✅ Testes de integração com **MockMvc** (AuthControllerIT, UserControllerIT)
- ✅ Testes de integração de contexto Spring completo (BecareApplicationTests)

---

## 🚀 Como rodar

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Executar
```bash
cd becare-api
mvn spring-boot:run
```

### Acessar
| Recurso | URL |
|---|---|
| Swagger UI | http://localhost:8080/swagger-ui.html |
| API Docs | http://localhost:8080/api-docs |
| H2 Console | http://localhost:8080/h2-console |

---

## 🔐 Autenticação

### 1. Registrar
```http
POST /api/v1/auth/register
Content-Type: application/json

{
  "name": "Ana Lima",
  "email": "ana@becare.com",
  "cpf": "123.456.789-00",
  "birthDate": "1995-06-15",
  "password": "senha123"
}
```

### 2. Login
```http
POST /api/v1/auth/login
Content-Type: application/json

{
  "email": "ana@becare.com",
  "password": "senha123"
}
```

### 3. Usar o token
```http
GET /api/v1/users
Authorization: Bearer <token_retornado>
```

> No Swagger UI: clique em **Authorize** (🔒) e cole o token.

---

## 🧪 Como rodar os testes

```bash
cd becare-api
mvn test
```

### Cobertura de testes
- `UserServiceTest` – 6 testes unitários (Mockito)
- `AuthServiceTest` – 3 testes unitários (Mockito)
- `JwtServiceTest` – 5 testes unitários
- `BecareApplicationTests` – 9 testes de integração com contexto Spring (H2)
- `AuthControllerIT` – 7 testes de integração HTTP via MockMvc
- `UserControllerIT` – 4 testes de integração HTTP via MockMvc

---

## 🏗️ Arquitetura

```
Controller → Interface → Service (impl) → Repository → Entity
               ↑
           JwtService (Security)
```

### Camadas
- **Controller** – recebe requisições REST, depende de interfaces de serviço (DIP)
- **service/interfaces** – contratos (`IUserService`, `IAuthService`, `IPostService`, `IBadgeService`, `IChallengeService`, `IReportService`)
- **Service** – implementações das interfaces com regras de negócio encapsuladas
- **Repository** – acesso a dados via Spring Data JPA
- **Security** – `JwtAuthenticationFilter` + `SecurityConfig` (stateless)
- **Config** – `OpenApiConfig` com bearer auth e `@Schema` nos DTOs

### Tecnologias
- Java 17
- Spring Boot 3.2.5
- Spring Security
- JJWT 0.12.6
- H2 (dev/teste) + Flyway
- Springdoc OpenAPI 2.5.0
- Lombok
- JUnit 5 + Mockito + MockMvc
