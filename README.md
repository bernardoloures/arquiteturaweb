# 📝 Projeto: API REST CRUD com Spring Boot MVC e Lista em Memória

## 📖 Descrição do Projeto

Este projeto é uma aplicação **Spring Boot** que implementa uma **API RESTful** para gerenciamento de mensagens.  
O objetivo é demonstrar a estrutura de um projeto com **arquitetura MVC (Model-View-Controller)**, realizando operações de **CRUD (Create, Read, Update, Delete)** sobre uma lista mantida **em memória**, sem uso de banco de dados.

A aplicação está dividida em três camadas principais:
- **Model:** representa os dados (classe `Mensagem`)
- **Service:** contém a lógica de negócio (`MensagemService`)
- **Controller:** expõe os endpoints da API (`MensagemController`)

---

## ⚙️ Instruções de Execução

### ✅ Pré-requisitos
- Java **17+**
- Maven instalado **(ou use o Maven Wrapper `./mvnw`)**
- IDE de sua preferência (VS Code, IntelliJ, Eclipse etc.)

### 🚀 Passos para execução

1. **Clone o repositório:**
   ```bash
   git clone https://github.com/SEU_USUARIO/mensagens-springboot.git
   cd mensagens-springboot
Executar o projeto:

Se você tiver o Maven instalado:

bash
Copiar código
mvn spring-boot:run
Se não tiver Maven, use o Maven Wrapper:

bash
Copiar código
./mvnw spring-boot:run
A aplicação será iniciada em:

arduino
Copiar código
http://localhost:8080
🌐 Endpoints da API
Método	Endpoint	Descrição
POST	/mensagens	Cria uma nova mensagem
GET	/mensagens	Lista todas as mensagens
GET	/mensagens/{id}	Busca mensagem por ID
PUT	/mensagens/{id}	Atualiza uma mensagem existente
DELETE	/mensagens/{id}	Remove uma mensagem da lista

💬 Exemplos de Requisições HTTP (JSON)
➕ Criar uma mensagem (POST)
Requisição:

bash
Copiar código
POST /mensagens
Content-Type: application/json
Body:

json
Copiar código
{
  "texto": "Minha primeira mensagem"
}
Resposta (201 Created):

json
Copiar código
{
  "id": 1,
  "texto": "Minha primeira mensagem"
}
📄 Listar todas as mensagens (GET)
Requisição:

bash
Copiar código
GET /mensagens
Resposta (200 OK):

json
Copiar código
[
  {
    "id": 1,
    "texto": "Minha primeira mensagem"
  },
  {
    "id": 2,
    "texto": "Segunda mensagem de exemplo"
  }
]
🔍 Buscar mensagem por ID (GET)
Requisição:

bash
Copiar código
GET /mensagens/1
Resposta (200 OK):

json
Copiar código
{
  "id": 1,
  "texto": "Minha primeira mensagem"
}
✏️ Atualizar mensagem (PUT)
Requisição:

bash
Copiar código
PUT /mensagens/1
Content-Type: application/json
Body:

json
Copiar código
{
  "texto": "Mensagem atualizada com sucesso"
}
Resposta (200 OK):

json
Copiar código
{
  "id": 1,
  "texto": "Mensagem atualizada com sucesso"
}
❌ Excluir mensagem (DELETE)
Requisição:

bash
Copiar código
DELETE /mensagens/1
Resposta (204 No Content):

php-template
Copiar código
<sem corpo>
🧩 Observações
Os dados são armazenados apenas em memória, utilizando uma lista (List<Mensagem>).
Ao encerrar a aplicação, todas as mensagens são perdidas.

O projeto utiliza o padrão MVC e as dependências:

spring-boot-starter-web

spring-boot-devtools

📚 Tecnologias Utilizadas
Java 17

Spring Boot 3

Maven

RESTful API

Postman / Insomnia (para testes)
