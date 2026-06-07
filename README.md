# 💈 Barbearia API - Sistema de Agendamento Fullstack

> Status do Projeto: 🚀 Em desenvolvimento

Sistema de agendamento online para barbearias e clínicas, focado em resolver o problema real de gerenciamento de horários, otimização de tempo dos profissionais e facilidade de agendamento para os clientes.

---

## 🎯 Objetivo do Projeto

O objetivo principal deste projeto é demonstrar a construção de uma aplicação robusta utilizando a stack corporativa **Java (Spring Boot) + React**. 
A aplicação resolve um problema clássico de lógica de negócio: a **gestão de agendas sem conflitos de horários**, garantindo integridade de dados e uma experiência fluida para o usuário final.

---

## 🏗️ O que já foi feito (Backend)

Até o momento, a base do ecossistema do backend foi construída seguindo as melhores práticas de arquitetura em camadas (`Controller` -> `Service` -> `Repository`).

### 🗄️ Modelagem de Dados & Persistência (JPA/Hibernate)
* Mapeamento completo do banco de dados relacional utilizando o **Hibernate**.
* Modelagem de entidades principais: `Usuario` (Clientes e Barbeiros), `Servico` e `Agendamento`.
* Uso de propriedades inteligentes de carregamento (`FetchType.LAZY`) para otimização de performance nas consultas.

### 💼 Regras de Negócio Implementadas
* **Cálculo Automatizado de Tempo:** O backend recebe apenas o horário de início e calcula automaticamente o horário de término cruzando os dados com a duração cadastrada daquele serviço.
* **Algoritmo de Prevenção de Conflitos:** Implementação de query JPQL customizada para validação de concorrência. O sistema barra agendamentos caso o barbeiro já possua um atendimento ativo que se sobreponha ao horário solicitado.

### 🌐 Camada de API REST & DTOs
* Criação de endpoints para `Criar Agendamento`, `Listar Agendamentos por Barbeiro` e `Cancelar Agendamento`.
* Uso estrito de **Java Records como DTOs** (Data Transfer Objects), garantindo que dados sensíveis não sejam expostos e desacoplando a visão do banco da visão da API.
* Uso da anotação `@Transactional` para garantir a atomicidade das operações no banco de dados.

---

## 🛠️ Tecnologias Utilizadas

* **Java 23**
* **Spring Boot 4.0.6**
* **Spring Data JPA**
* **Hibernate**
* **Driver MySQL Connector**
* **Lombok**
* **Jakarta Validation** (Validação de dados na API)

---

## 🔮 O que será feito em breve (Roadmap)

O projeto continua evoluindo! Os próximos passos planejados para o desenvolvimento são:

### 🔒 Segurança & Controle de Acesso
* Implementação do **Spring Security + JWT** (JSON Web Tokens) para autenticação de usuários.
* Separação de perfis de acesso (Roles): Clientes poderão agendar apenas para si mesmos, enquanto Barbeiros e Admins terão acesso a dashboards de gerenciamento.

### 💻 Frontend (React + TypeScript)
* Construção da interface web utilizando **React** e **Vite**.
* Estilização moderna com **TailwindCSS** e componentes **Shadcn/ui**.
* Integração com biblioteca de calendário dinâmico para exibição visual dos horários livres/ocupados.
* Gerenciamento de estado e consumo da API utilizando **Axios** ou **TanStack Query**.

### 🐳 Infraestrutura
* Configuração do banco de dados via **Docker Compose** para facilitar o setup do projeto por outros desenvolvedores.
* Uso do **Flyway** para gerenciamento de migrations do banco de dados.

---

## 🚀 Como Rodar o Backend Localmente

1. Clone o repositório:
   ```bash
   git clone [https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git](https://github.com/SEU_USUARIO/SEU_REPOSITORIO.git)
