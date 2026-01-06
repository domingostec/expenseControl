# 💸 Expense Control API

Uma **API REST** simples e eficiente para controle de despesas, desenvolvida com **Spring Boot**, **JPA/Hibernate** e **H2 Database**.

> Projeto ideal para estudo de backend, boas práticas com Spring, JPA e persistência de dados.

---

## 🚀 Tecnologias Utilizadas

* ☕ **Java 17**
* 🌱 **Spring Boot 3.2**
* 🗄️ **Spring Data JPA (Hibernate)**
* 🧪 **H2 Database (em memória)**
* 🔄 **Maven**

---

## 📂 Estrutura do Projeto

```text
src/main/java/com/expenseControl
├── controller
│   └── ExpenseController.java
├── model
│   └── ExpenseModel.java
├── repository
│   └── ExpenseRepository.java
├── service
│   └── ExpenseService.java
└── ExpenseControlApplication.java
```

---

## 📌 Modelo de Dados (Expense)

| Campo    | Tipo      | Descrição           |
| -------- | --------- | ------------------- |
| id       | Long      | Identificador único |
| expense  | String    | Nome da despesa     |
| amount   | double    | Valor da despesa    |
| category | String    | Categoria           |
| date     | LocalDate | Data da despesa     |

---

## 🔗 Endpoints da API

### ➕ Criar uma despesa

**POST** `/expenses`

```json
{
  "expense": "Gym",
  "amount": 37.80,
  "category": "Fitness",
  "date": "2023-04-15"
}
```

---

### 📄 Listar todas as despesas

**GET** `/expenses`

---

### 🔍 Buscar despesas por categoria

**GET** `/expenses/category/{category}`

Exemplo:

```
/expenses/category/Fitness
```

---

### 📆 Calcular total por período

**GET** `/expenses/period?startDate=YYYY-MM-DD&endDate=YYYY-MM-DD`

Exemplo:

```
/expenses/period?startDate=2023-01-01&endDate=2023-12-31
```

---

## 🧪 Console do Banco H2

Acesse no navegador:

```
http://localhost:8080/h2-console
```

Configurações:

* **JDBC URL:** `jdbc:h2:mem:testdb`
* **User:** `sa`
* **Password:** *(vazio)*

---

## ⚙️ Configuração Principal (`application.properties`)

```properties
spring.datasource.url=jdbc:h2:mem:testdb;DB_CLOSE_DELAY=-1
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

spring.jpa.database-platform=org.hibernate.dialect.H2Dialect
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

---

## 🧠 Aprendizados do Projeto

* Uso correto de **Spring MVC**
* Persistência com **Hibernate + JPA**
* Configuração de banco em memória (**H2**)
* Leitura e interpretação de logs do Hibernate
* Boas práticas de API REST

---

## 🔮 Próximos Passos (Melhorias Futuras)

* [ ] Usar `BigDecimal` para valores monetários
* [ ] Criar DTOs
* [ ] Validações com `@NotNull` e `@Positive`
* [ ] Tratamento global de exceções
* [ ] Integração com PostgreSQL ou MySQL
* [ ] Versionamento da API (`/api/v1`)

---

## 🧑‍💻 Autor

**Matheus Domingos**
Projeto desenvolvido para estudo e evolução em backend com Spring Boot.

---

🔥 *Qualquer sugestão ou melhoria é bem-vinda!*
