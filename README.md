# WegAsset Control

Sistema de Monitoramento e Gestão de Ativos Industriais desenvolvido em Java puro, via console, simulando uma solução interna da WEG para controle de ativos, sensores, alertas e manutenções em ambiente fabril.

## 📌 Objetivo

O sistema tem como objetivo permitir que equipes técnicas e administrativas acompanhem, de forma organizada, os ativos industriais instalados nos diferentes setores da fábrica — motores, sensores, painéis e inversores — evitando falhas, paradas inesperadas e perda de produtividade através do registro estruturado de leituras, alertas e manutenções.

## 📋 Contexto da Situação de Aprendizagem

Em ambientes fabris, ativos industriais apresentam sinais de atenção (temperatura elevada, vibração fora do padrão, consumo de corrente acima do esperado) que precisam ser monitorados. Sem um registro organizado, é difícil identificar prioridades, acompanhar manutenções e consultar o histórico dos equipamentos.

O WegAsset Control simula essa solução: um sistema Java em console, com login, controle de permissões por perfil de acesso, e arquitetura em camadas (MVC + Service + Repository), armazenando os dados em memória com `HashMap`.

## 👥 Integrantes do grupo (Grupo D)

| Nome | 
|---|
| _Arthur Miguel Schlichting_    |
| _Luiz Ghustavo Ortiz Barcelos_ | 
| _Nathan Batista Da Silva_      | 
| _Heitor Grabowski Klimkowski_  | 
| _Joao Victor Junckes Ullmann (Ausente pois estava de atestado)_ |

## 🏗️ Arquitetura utilizada

O projeto segue a arquitetura **MVC** com camadas adicionais de **Service** e **Repository**:

- **Entity** — representação dos objetos do sistema (`Usuario`, `Setor`, `AtivoIndustrial`, `Sensor`, `Alerta`, `Tecnico`, `Manutencao`)
- **Repository** — armazenamento em memória usando `HashMap`/`Map`
- **Service** — regras de negócio e validações
- **Controller** — orquestração entre View e Service
- **View** — interação via console (a View não acessa o Repository diretamente)
- **Enums** — `PerfilAcesso`, `StatusAtivo`, `NivelAlerta`, `StatusAlerta`, `StatusManutencao`
- **Exception** — tratamento de erros com exceções customizadas (`RegraNegocioException`, `EntidadeNaoEncontradaException`, `AcessoNegadoException`)

## 🛠️ Tecnologias utilizadas

- Java puro (sem frameworks)
- Execução via console
- Programação Orientada a Objetos (POO)
- `HashMap`/`Map` para persistência em memória
- Tratamento de exceções com `try/catch`

## ✅ Funcionalidades implementadas


### Login e usuários
- [X] Cadastrar, listar, editar e inativar usuários
- [X] Login com usuário e senha
- [X] Bloqueio de usuários inativos
- [X] Controle de permissões por perfil

### Setores
- [X] Cadastrar, listar, buscar, editar e inativar setores

### Ativos industriais
- [X] Cadastrar, listar, buscar (por ID e código patrimonial), editar e inativar ativos
- [X] Listar ativos por status e por setor

### Sensores - No futuro
- [ ] Cadastrar, listar, buscar sensores
- [ ] Listar sensores por ativo
- [ ] Atualizar valor atual do sensor
- [ ] Inativar sensor

### Alertas - No futuro
- [ ] Registrar alerta manual e gerar alerta automático
- [ ] Listar alertas (gerais, abertos, por ativo)
- [ ] Atualizar/finalizar status do alerta

### Técnicos e manutenções - No futuro
- [ ] Cadastrar, listar, editar e inativar técnicos
- [ ] Abrir, atribuir técnico, registrar observação e finalizar manutenção
- [ ] Listar manutenções abertas e por técnico

### Relatórios - No futuro
- [ ] Total de ativos, ativos por status, ativos críticos
- [ ] Alertas abertos e críticos
- [ ] Manutenções abertas e por técnico

## 🔐 Perfis de acesso

| Perfil | Permissões |
|---|---|
| **Administrador** | Acesso completo: usuários, setores, ativos, sensores, alertas, técnicos, manutenções e relatórios |
| **Supervisor** | Gerencia setores, ativos, sensores, alertas, técnicos, manutenções e relatórios (não altera perfis administrativos) |
| **Técnico** | Consulta ativos, sensores e alertas; atualiza manutenções atribuídas a ele |
| **Operador** | Apenas consulta ativos, setores e alertas abertos |


## ▶️ Como executar o projeto

1. Clone o repositório:
   ```bash
   git clone https://github.com/CTWturma81/WegAssetControl-grupoD.git
   ```
2. Abra o projeto em uma IDE Java (IntelliJ, Eclipse, VS Code, etc.)
3. Certifique-se de ter o **JDK instalado** (versão 17 ou superior recomendada)
4. Execute a classe `Main.java` localizada em `src/main/Main.java`
5. Faça login utilizando um dos usuários de teste listados acima
6. Navegue pelos menus de acordo com o perfil de acesso do usuário logado

## 📁 Estrutura do projeto

```
src
 └── main
      ├── Main.java
      ├── entity/
      ├── enums/
      ├── repository/
      ├── service/
      ├── controller/
      ├── view/
      └── exception/
```

## 📊 Regras de leitura dos sensores

| Tipo de sensor | Normal | Alerta médio | Alerta crítico |
|---|---|---|---|
| Temperatura | Até 70 °C | 71 °C até 85 °C | Acima de 85 °C |
| Vibração | Até 4.5 mm/s | 4.6 até 7.0 mm/s | Acima de 7.0 mm/s |
| Corrente | Até 100 A | 101 A até 130 A | Acima de 130 A |

---

Projeto desenvolvido para a Situação de Aprendizagem **WegAsset Control** — CentroWEG, Grupo D.
