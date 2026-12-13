# 📋 Task Board — Gestão de Tarefas com Design Patterns em Java

Sistema de gerenciamento de tarefas estilo Kanban executado via console em Java puro, projetado para aplicar na prática **6 Design Patterns clássicos** de forma integrada e desacoplada.

---

## 🏗️ Arquitetura e Design Patterns Aplicados

O projeto foi organizado por responsabilidades, evitando condicionais complexas (`if/else` e `switch`) espalhadas pelo domínio:

- **Strategy (`src/priority`)**: Encapsula as regras de negócio de cada nível de urgência (`CriticPriority`, `HighPriority`, `MediumPriority`, `LowPriority`). Cada estratégia define dinamicamente o prazo limite de SLA (`defineSla`) e se a tarefa exige escalonamento imediato (`shouldNotifyManager`).
- **State (`src/status`)**: Controla o ciclo de vida das tarefas no quadro (`ToDoStatus`, `InProgressStatus`, `DoneStatus`, `CanceledStatus`). Cada estado gerencia suas próprias transições bidirecionais (`nextState` / `previousState`), bloqueia movimentações inválidas lançando `IllegalStateException` e sinaliza estados finais (`isFinal`) para registro automático de encerramento.
- **Chain of Responsibility (`src/chain`)**: Valida os dados de entrada antes que qualquer tarefa seja adicionada ao board, encadeando verificadores independentes (`UserValidator` ➔ `TitleValidator` ➔ `DescriptionValidator`).
- **Observer (`src/observer`)**: Desacopla o sistema de alertas dos eventos do quadro (`EnumEventObserver`). O `ManagerAlertObserver` monitora criações, movimentações e trocas de prioridade, notificando o gestor sempre que tarefas de alta criticidade sofrem alterações.
- **Facade (`src/facade`)**: A classe `BoardFacade` oferece uma interface simplificada e de alto nível para a camada de apresentação (`Main`), orquestrando validações, persistência em memória, mudanças de estado e disparos de eventos.
- **Singleton (`BoardFacade`)**: Garante uma instância única e centralizada do quadro de tarefas durante todo o ciclo de execução da aplicação.

---

## 📂 Estrutura de Pastas

```text
src/
├── chain/        # Validadores encadeados (Chain of Responsibility)
├── domain/       # Entidade principal (Task)
├── facade/       # Orquestração e instância única (Facade + Singleton)
├── observer/     # Eventos e notificações ao gestor (Observer)
├── priority/     # Políticas de SLA e criticidade (Strategy)
├── status/       # Máquina de estados do Kanban (State)
└── Main.java     # Interface interativa via console (Scanner)
```

---

## ⚙️ Funcionalidades

1. **Criar nova tarefa** com validação encadeada e cálculo automático de SLA.
2. **Avançar e retroceder status** respeitando as regras de transição do fluxo (`TO_DO` ⇄ `IN_PROGRESS` ➔ `DONE`).
3. **Cancelar tarefas** registrando automaticamente a data/hora de encerramento (`endsAt`).
4. **Alterar prioridade** em tempo de execução com recálculo dinâmico do prazo de SLA e disparo de alerta.
5. **Consultar tarefas** individualmente por ID ou listar todo o quadro.

---

## 🚀 Como Executar

1. Certifique-se de ter o **Java JDK 17+** instalado.
2. Clone o repositório e acesse a pasta raiz do projeto:
   ```bash
   git clone https://github.com/kazuhirobruno/tasklist-design-patterns
   cd tasklist-design-patterns
   ```
3. Compile e execute a classe principal:
   ```bash
   javac src/Main.java
   java src.Main
   ```
