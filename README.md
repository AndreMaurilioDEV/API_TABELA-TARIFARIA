# API de Tabela Tarifária de Água

API REST para gerenciamento e cálculo progressivo de tarifas de água por
categorias de consumidores e faixas de consumo.
---

## Pré-requisitos

| Ferramenta | Versão mínima |
|------------|---------------|
| Java       | 17            |
| Maven      | 3.8+          |
| Docker     | 20+           |

---

## Configuração do Ambiente

### 1. Configurar as variáveis do banco

Copie o arquivo de exemplo e preencha com suas credenciais:

```bash
cp .env.example .env
```

`.env`:
```env
DB_NAME=tarifasdb
DB_USERNAME=postgres
DB_PASSWORD=postgres
DB_PORT=5432
```

### 2. Configurar o application.properties

Copie o arquivo de exemplo:

```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
```

Preencha com as mesmas credenciais do `.env`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/tarifasdb
spring.datasource.username=postgres
spring.datasource.password=postgres
spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.database-platform=org.hibernate.dialect.PostgreSQLDialect
spring.jpa.hibernate.ddl-auto=update
```

### 3. Subir o banco com Docker

```bash
docker-compose up -d
```

Verifique se o container está rodando:

```bash
docker ps
```

---

## Instalação e Execução

```bash
# Clone o repositório
git clone https://github.com/seu-usuario/agua-tarifas.git
cd agua-tarifas

# Execute a aplicação
mvn spring-boot:run
```

A API ficará disponível em `http://localhost:8080`.

---

## Banco de Dados

O projeto utiliza **JPA Schema Generation** para criação automática das tabelas.
Ao subir a aplicação com o banco rodando, o Hibernate cria automaticamente
todas as tabelas com base nas entidades mapeadas, sem necessidade de executar
scripts SQL manualmente.

```properties
spring.jpa.hibernate.ddl-auto=create
```

---

## Estrutura de Pacotes

```
src/main/java/
├── controller/
│   ├── TabelaTarifariaController.java
│   └── CalculoController.java
├── service/
│   ├── TabelaTarifariaService.java
│   └── CalculoService.java
├── repository/
│   ├── TabelaTarifariaRepository.java
│   ├── CategoriaTarifaRepository.java
│   └── FaixaConsumoRepository.java
├── entity/
│   ├── TabelaTarifaria.java
│   ├── CategoriaTarifa.java
│   ├── FaixaConsumo.java
│   └── enums/
│       └── CategoriaEnum.java
├── dto/
│   ├── request/
│   │   ├── TabelaTarifariaRequestDto.java
│   │   ├── CategoriaRequestDto.java
│   │   ├── FaixaConsumoRequestDto.java
│   │   └── CalculoRequestDto.java
│   └── response/
│       ├── TabelaTarifariaResponseDto.java
│       ├── CategoriaResponseDto.java
│       ├── FaixaConsumoResponseDto.java
│       ├── CalculoResponseDto.java
│       └── DetalhamentoResponseDto.java
├── mapper/
│   └── TabelaTarifariaMapper.java
└── exception/
    ├── GlobalExceptionHandler.java
    ├── RecursoNaoEncontradoException.java
    └── RegraDeNegocioException.java
```

---

## Como Testar a Aplicação

Com a aplicação rodando, utilize o **Postman** ou qualquer cliente HTTP para testar os endpoints.

### Passo 1 — Criar uma tabela tarifária

**`POST http://localhost:8080/api/tabelas-tarifarias`**

```json
{
  "nome": "Tabela Tarifária 2025",
  "descricao": "Tabela padrão 2025",
  "vigencia": "2025-01-01",
  "categorias": [
    {
      "categoria": "INDUSTRIAL",
      "faixas": [
        { "inicio": 0,  "fim": 10,    "valorUnitario": 1.00 },
        { "inicio": 11, "fim": 20,    "valorUnitario": 2.00 },
        { "inicio": 21, "fim": 30,    "valorUnitario": 3.00 },
        { "inicio": 31, "fim": 99999, "valorUnitario": 4.50 }
      ]
    },
    {
      "categoria": "PARTICULAR",
      "faixas": [
        { "inicio": 0,  "fim": 10,    "valorUnitario": 0.80 },
        { "inicio": 11, "fim": 20,    "valorUnitario": 1.60 },
        { "inicio": 21, "fim": 30,    "valorUnitario": 2.40 },
        { "inicio": 31, "fim": 99999, "valorUnitario": 3.20 }
      ]
    },
    {
      "categoria": "COMERCIAL",
      "faixas": [
        { "inicio": 0,  "fim": 10,    "valorUnitario": 1.50 },
        { "inicio": 11, "fim": 20,    "valorUnitario": 2.50 },
        { "inicio": 21, "fim": 30,    "valorUnitario": 3.50 },
        { "inicio": 31, "fim": 99999, "valorUnitario": 5.00 }
      ]
    },
    {
      "categoria": "PUBLICO",
      "faixas": [
        { "inicio": 0,  "fim": 10,    "valorUnitario": 0.60 },
        { "inicio": 11, "fim": 20,    "valorUnitario": 1.20 },
        { "inicio": 21, "fim": 30,    "valorUnitario": 1.80 },
        { "inicio": 31, "fim": 99999, "valorUnitario": 2.40 }
      ]
    }
  ]
}
```

### Passo 2 — Listar tabelas cadastradas

**`GET http://localhost:8080/api/tabelas-tarifarias`**

Confirme que a tabela criada aparece no retorno.

### Passo 3 — Calcular o valor a pagar

**`POST http://localhost:8080/api/calculos`**

```json
{
  "categoria": "INDUSTRIAL",
  "consumo": 18
}
```

Retorno esperado:

```json
{
  "categoria": "INDUSTRIAL",
  "consumoTotal": 18,
  "valorTotal": 26.00,
  "detalhamento": [
    {
      "faixa": { "inicio": 0, "fim": 10 },
      "m3Cobrados": 10,
      "valorUnitario": 1.00,
      "subtotal": 10.00
    },
    {
      "faixa": { "inicio": 11, "fim": 20 },
      "m3Cobrados": 8,
      "valorUnitario": 2.00,
      "subtotal": 16.00
    }
  ]
}
```

### Passo 4 — Excluir uma tabela

**`DELETE http://localhost:8080/api/tabelas-tarifarias/{id}`**

A tabela é deletada e não pode mais ser usada em cálculos futuros.

---

## Endpoints

| Método   | URL                            | Descrição                         |
|----------|--------------------------------|-----------------------------------|
| `POST`   | `/api/tabelas-tarifarias`      | Criar tabela tarifária completa   |
| `GET`    | `/api/tabelas-tarifarias`      | Listar todas as tabelas           |
| `DELETE` | `/api/tabelas-tarifarias/{id}` | Deleta uma tabela                 |
| `POST`   | `/api/calculos`                | Calcular valor a pagar            |

---

## Regras de Negócio

| Regra              | Descrição                                                            |
|--------------------|----------------------------------------------------------------------|
| Não sobreposição   | Faixas não podem ter intervalos que se cruzam                        |
| Ordem válida       | `inicio < fim` em cada faixa                                         |
| Cobertura completa | A primeira faixa deve iniciar em `0`                                 |
| Tabela ativa       | O cálculo utiliza sempre a tabela ativa mais recente                 |
| Parametrização     | Mudanças nas faixas/valores refletem nos cálculos sem alterar código |

---

## Comandos úteis do Docker

```bash
# Parar o container
docker-compose down

# Iniciar novamente
docker-compose up -d

# Ver logs do banco
docker logs postgres-agua
```
