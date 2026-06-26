# Padrões de Projeto, Parte II: Padrões Comportamentais
### Command Pattern e Chain of Responsibility Pattern

---

## 1. Introdução

Quando começamos a desenvolver sistemas de software, é natural que, com o tempo, os problemas que enfrentamos comecem a se repetir. Autenticação de usuários, criação de objetos complexos, notificação de mudanças de estado — esses são exemplos de situações que surgem em praticamente qualquer projeto. Foi justamente para lidar com essa realidade que surgiram os **Design Patterns**, ou Padrões de Projeto.

Os padrões de projeto são soluções consolidadas para problemas recorrentes no desenvolvimento de software orientado a objetos. Eles não são trechos de código prontos para copiar e colar, mas sim guias conceituais que descrevem como estruturar classes e objetos para resolver determinado tipo de problema de forma elegante, flexível e reutilizável. O conceito foi popularizado pelo livro *Design Patterns: Elements of Reusable Object-Oriented Software*, publicado em 1994 pelo grupo conhecido como "Gang of Four" (GoF), composto por Erich Gamma, Richard Helm, Ralph Johnson e John Vlissides.

Os padrões são divididos em três categorias: **criacionais** (focados na criação de objetos), **estruturais** (focados na composição de classes e objetos) e **comportamentais** (focados na comunicação e responsabilidade entre objetos). Esta atividade aborda dois padrões da categoria comportamental: o **Command** e o **Chain of Responsibility**.

O objetivo é estudar esses padrões em profundidade, compreender os problemas que eles resolvem e aplicá-los em um cenário real e original: um **sistema de gerenciamento de pedidos de uma loja virtual**.

---

## 2. Estudo dos Padrões

### 2.1 Command Pattern

#### Intenção

O padrão Command transforma uma solicitação em um objeto independente. Essa transformação permite que a requisição seja parametrizada, armazenada, enfileirada, registrada em histórico ou até desfeita (undo). Em outras palavras, o padrão desacopla quem faz a solicitação de quem sabe como executá-la.

#### Problema que ele resolve

Imagine um sistema em que um botão de interface gráfica precisa disparar ações diferentes dependendo do contexto: às vezes cria um pedido, às vezes cancela, às vezes finaliza. Se o botão precisar conhecer diretamente todos os objetos e métodos que executam essas ações, ele ficará fortemente acoplado a eles. Qualquer mudança na lógica de negócio exige alterações no botão, e o código cresce de forma desorganizada.

O Command resolve isso encapsulando cada ação em um objeto próprio, com uma interface comum. O botão passa a conhecer apenas essa interface, sem saber nada sobre como cada ação funciona internamente.

#### Quando utilizar

- Quando você precisa parametrizar objetos com operações.
- Quando deseja enfileirar ou agendar operações para execução futura.
- Quando precisa implementar operações reversíveis (undo/redo).
- Quando quer registrar um histórico de ações executadas.
- Quando quer suportar transações, permitindo reverter um conjunto de operações em caso de falha.

#### Estrutura (participantes)

| Participante | Responsabilidade |
|---|---|
| **Command** | Interface que declara o método `executar()` |
| **ConcreteCommand** | Implementa `executar()` e delega a ação ao Receiver |
| **Receiver** | Contém a lógica de negócio real |
| **Invoker** | Armazena e dispara os comandos sem conhecer sua implementação |
| **Client** | Cria os ConcreteCommands e os associa ao Invoker |

#### Funcionamento passo a passo

1. O **Client** instancia um ConcreteCommand e passa o Receiver para ele.
2. O **Invoker** recebe o comando e o armazena.
3. Quando necessário, o Invoker chama `executar()` no comando.
4. O **ConcreteCommand** delega a execução ao Receiver.
5. O **Receiver** realiza a operação de fato.

#### Vantagens

- Separa o remetente da solicitação do objeto que a executa.
- Facilita a adição de novos comandos sem alterar o Invoker ou o Receiver.
- Permite histórico, undo/redo e filas de execução.
- Segue os princípios de responsabilidade única (SRP) e aberto/fechado (OCP).

#### Desvantagens

- Pode aumentar o número de classes no sistema, já que cada ação vira uma classe.
- Para sistemas com poucas ações, pode ser considerado uma complexidade desnecessária.

#### Exemplo simples de uso

Um caixa eletrônico que registra operações (saque, depósito, transferência) como objetos Command, permitindo cancelar a última operação ou exibir o extrato de transações.

---

### 2.2 Chain of Responsibility Pattern

#### Intenção

O padrão Chain of Responsibility cria uma cadeia de objetos que são candidatos a tratar uma solicitação. A requisição percorre a cadeia até que algum objeto a trate — ou até o fim da cadeia, se nenhum handler for capaz de processá-la.

#### Problema que ele resolve

Em muitos sistemas, uma solicitação precisa passar por várias etapas de validação ou processamento antes de ser concluída. Se toda essa lógica estiver concentrada em um único método, o código vira um amontoado de `if/else` aninhados, difícil de manter e impossível de estender sem mexer no código existente.

O Chain of Responsibility distribui essa responsabilidade entre objetos especializados, organizados em cadeia. Cada um decide se trata a solicitação ou a passa adiante.

#### Quando utilizar

- Quando mais de um objeto pode tratar uma solicitação e o handler adequado não é conhecido de antemão.
- Quando você quer passar uma solicitação por uma sequência de filtros ou validações.
- Quando o conjunto de handlers deve ser configurável dinamicamente.
- Quando quer evitar acoplamento entre o remetente da solicitação e seus possíveis tratadores.

#### Estrutura (participantes)

| Participante | Responsabilidade |
|---|---|
| **Handler** | Interface ou classe abstrata com o método `processar()` e referência ao próximo handler |
| **ConcreteHandler** | Implementa `processar()` e decide se trata ou passa adiante |
| **Client** | Monta a cadeia e envia a solicitação ao primeiro handler |

#### Funcionamento passo a passo

1. O **Client** monta a cadeia ligando os handlers em sequência (`setProximo()`).
2. O **Client** envia a solicitação ao primeiro handler.
3. O handler verifica se consegue tratar a solicitação.
4. Se sim, processa e pode (ou não) repassar ao próximo.
5. Se não, repassa diretamente ao próximo handler.
6. O processo se repete até o fim da cadeia.

#### Vantagens

- Reduz o acoplamento entre quem envia e quem trata a solicitação.
- Facilita adicionar ou remover handlers sem alterar os demais.
- Segue o princípio da responsabilidade única: cada handler cuida de uma coisa só.
- A ordem da cadeia pode ser configurada em tempo de execução.

#### Desvantagens

- Não há garantia de que a solicitação será tratada se nenhum handler for capaz.
- Pode ser difícil depurar o fluxo quando a cadeia é longa.
- A solicitação pode percorrer toda a cadeia sem ser tratada, o que exige atenção.

#### Exemplo simples de uso

Um sistema de suporte técnico onde uma chamada é encaminhada primeiro ao atendente nível 1; se ele não conseguir resolver, vai ao nível 2; se ainda não, ao especialista técnico.

---

## 3. Construção do Cenário

### Contexto

Uma loja virtual chamada **ShopFlow** processa centenas de pedidos por dia. Cada pedido passa por um fluxo bem definido: é criado, validado, pago, verificado no estoque e finalmente enviado ao cliente. Ao mesmo tempo, a interface do sistema oferece botões de ação para os atendentes: criar pedido, cancelar pedido e finalizar pedido manualmente.

### Objetivo

Modelar o sistema de forma que:

1. As ações dos botões (criar, cancelar, finalizar) sejam disparadas de forma desacoplada, com histórico de execução — aplicando o **Command Pattern**.
2. O fluxo de processamento do pedido passe por etapas encadeadas de forma independente — aplicando o **Chain of Responsibility**.

### Ações possíveis

- **Criar pedido**: registra um novo pedido no sistema.
- **Cancelar pedido**: cancela um pedido existente.
- **Finalizar pedido**: marca o pedido como concluído manualmente.

### Fluxo completo do sistema

```
[Atendente clica em botão]
       ↓
[BotaoInvoker executa o Command]
       ↓
[Command delega ao PedidoReceiver]
       ↓
[PedidoReceiver registra a ação]
       ↓
[Chain of Responsibility processa o pedido em etapas]
       ↓
[ValidacaoHandler → PagamentoHandler → EstoqueHandler → EnvioHandler]
       ↓
[Pedido enviado ao cliente]
```

---

## 4. Aplicação do Command

### Como o padrão foi aplicado

Cada ação do sistema (criar, cancelar, finalizar pedido) foi encapsulada em uma classe de comando separada. O invoker (`BotaoInvoker`) não sabe nada sobre o que cada botão faz — ele apenas armazena e dispara comandos.

### Identificação dos participantes

| Papel | Classe |
|---|---|
| **Client** | `Main.java` — instancia os comandos e os passa ao invoker |
| **Command** | `Command.java` — interface com o método `executar()` |
| **ConcreteCommands** | `CriarPedidoCommand`, `CancelarPedidoCommand`, `FinalizarPedidoCommand` |
| **Receiver** | `PedidoReceiver` — contém a lógica real de cada ação |
| **Invoker** | `BotaoInvoker` — armazena e executa os comandos, mantém histórico |

### Responsabilidade de cada classe

- **Command**: define o contrato que todos os comandos devem seguir.
- **CriarPedidoCommand**: ao ser executado, chama `criarPedido()` no receiver.
- **CancelarPedidoCommand**: chama `cancelarPedido()` no receiver.
- **FinalizarPedidoCommand**: chama `finalizarPedido()` no receiver.
- **PedidoReceiver**: contém a lógica real de negócio — o único que sabe *como* cada ação funciona.
- **BotaoInvoker**: recebe qualquer objeto que implemente `Command` e o executa, sem saber o que ele faz.

---

## 5. Aplicação do Chain of Responsibility

### Como o padrão foi aplicado

O pedido percorre uma cadeia de quatro handlers, cada um responsável por uma etapa do processamento. Se uma etapa falhar, a cadeia é interrompida ali mesmo, sem avançar para as próximas.

### Identificação dos participantes

| Papel | Classe |
|---|---|
| **Handler** | `Handler.java` — classe abstrata com `setProximo()` e `processar()` |
| **ConcreteHandlers** | `ValidacaoHandler`, `PagamentoHandler`, `EstoqueHandler`, `EnvioHandler` |

### Sequência da cadeia

```
ValidacaoHandler → PagamentoHandler → EstoqueHandler → EnvioHandler
```

### Funcionamento de cada etapa

1. **ValidacaoHandler**: verifica se o produto foi informado. Se inválido, interrompe.
2. **PagamentoHandler**: verifica se o valor do pedido é positivo. Se inválido, interrompe.
3. **EstoqueHandler**: verifica se o produto está disponível em estoque. Se não, interrompe.
4. **EnvioHandler**: confirma o envio do pedido ao cliente.

---

## 6. Justificativa

### Por que Command é adequado?

O sistema da ShopFlow precisa que os botões de ação funcionem de forma desacoplada da lógica de negócio. Com o Command, é possível adicionar novos tipos de ação (como "pausar pedido" ou "reprocessar pedido") sem alterar o `BotaoInvoker` nem o `PedidoReceiver`. Além disso, o histórico de comandos permite rastrear todas as ações realizadas, o que é fundamental em um sistema de e-commerce para auditoria.

### Por que Chain of Responsibility é adequado?

O fluxo de processamento de um pedido é naturalmente sequencial e condicional: só faz sentido verificar o pagamento se o pedido for válido; só faz sentido consultar o estoque se o pagamento for aprovado. O Chain of Responsibility modela exatamente esse comportamento, com cada etapa sendo uma classe independente. Adicionar uma nova etapa (como "verificação antifraude") significa apenas criar um novo handler e inseri-lo na cadeia, sem tocar nas demais classes.

### Benefícios combinados

- **Baixo acoplamento**: os botões não conhecem a lógica de negócio; os handlers não conhecem uns aos outros além do próximo na fila.
- **Alta coesão**: cada classe tem uma única responsabilidade bem definida.
- **Flexibilidade**: nova ação ou nova etapa de processamento = nova classe, sem refatoração do código existente.
- **Testabilidade**: cada comando e cada handler pode ser testado de forma isolada.

---

## 7. Solução Sem os Padrões

### Implementação conceitual

Sem os padrões, o código provavelmente ficaria concentrado em classes como `SistemaLoja` com métodos enormes:

```java
// Sem padrões — código problemático (conceitual, não compilar)
public class SistemaLoja {
    public void executarAcao(String acao, String produto, double valor, boolean emEstoque) {
        if (acao.equals("criar")) {
            System.out.println("Criando pedido de: " + produto);
        } else if (acao.equals("cancelar")) {
            System.out.println("Cancelando pedido de: " + produto);
        } else if (acao.equals("finalizar")) {
            System.out.println("Finalizando pedido de: " + produto);
        }

        // Processamento embutido no mesmo método
        if (produto == null || produto.isEmpty()) {
            System.out.println("Produto inválido.");
            return;
        }
        if (valor <= 0) {
            System.out.println("Valor inválido.");
            return;
        }
        if (!emEstoque) {
            System.out.println("Sem estoque.");
            return;
        }
        System.out.println("Pedido enviado.");
    }
}
```

### Problemas encontrados

- **Alto acoplamento**: a classe `SistemaLoja` conhece tudo — ações, validações, pagamento, estoque e envio.
- **Código repetitivo**: para adicionar um novo tipo de ação, precisamos alterar o método com mais um `else if`.
- **Muitos if/else**: o fluxo de processamento fica aninhado e difícil de ler.
- **Dificuldade de manutenção**: uma mudança em qualquer parte pode afetar o sistema todo.
- **Dificuldade de expansão**: adicionar "verificação antifraude" exige alterar a classe existente.
- **Violação do OCP**: a classe precisa ser modificada sempre que novas regras ou ações surgem.

### Comparação entre as abordagens

| Critério | Sem padrões | Com Command + Chain |
|---|---|---|
| Acoplamento | Alto — tudo em uma classe | Baixo — cada classe tem papel único |
| Manutenção | Difícil — qualquer mudança pode quebrar outros fluxos | Fácil — alterar uma classe não afeta as outras |
| Expansão | Exige modificar código existente | Basta criar uma nova classe |
| Legibilidade | Baixa — muitos `if/else` | Alta — fluxo declarativo e organizado |
| Testabilidade | Difícil — precisa testar o método inteiro | Fácil — cada unidade testada isoladamente |
| Histórico de ações | Não existe | Nativo no BotaoInvoker |
| Princípio OCP | Violado | Respeitado |
| Princípio SRP | Violado | Respeitado |

---

## 8. Diagrama UML (ASCII)

```
╔══════════════════════════════════════════════════════════════════╗
║                      COMMAND PATTERN                            ║
╚══════════════════════════════════════════════════════════════════╝

         ┌────────────────────┐
         │   <<interface>>    │
         │      Command       │
         │────────────────────│
         │ + executar(): void │
         └────────┬───────────┘
                  │ implements
       ┌──────────┼──────────────┐
       │          │              │
┌──────┴──────┐ ┌─┴───────────┐ ┌┴──────────────────┐
│  CriarPedido│ │CancelarPedido│ │FinalizarPedido     │
│  Command    │ │Command       │ │Command             │
│─────────────│ │─────────────│ │────────────────────│
│- receiver   │ │- receiver   │ │- receiver          │
│─────────────│ │─────────────│ │────────────────────│
│+executar()  │ │+executar()  │ │+executar()         │
└──────┬──────┘ └──┬──────────┘ └┬───────────────────┘
       │           │             │
       └─────────┬─┘─────────────┘
                 │ usa
         ┌───────▼────────────┐
         │   PedidoReceiver   │
         │────────────────────│
         │- nomeProduto       │
         │────────────────────│
         │+ criarPedido()     │
         │+ cancelarPedido()  │
         │+ finalizarPedido() │
         └────────────────────┘

         ┌────────────────────┐
         │   BotaoInvoker     │         ┌──────────────┐
         │────────────────────│ usa     │   Command    │
         │- historico: List   │────────►│  (interface) │
         │────────────────────│         └──────────────┘
         │+ executarComando() │
         │+ exibirHistorico() │
         └────────────────────┘


╔══════════════════════════════════════════════════════════════════╗
║              CHAIN OF RESPONSIBILITY PATTERN                    ║
╚══════════════════════════════════════════════════════════════════╝

         ┌─────────────────────────┐
         │    <<abstract>>         │
         │        Handler          │
         │─────────────────────────│
         │# proximo: Handler       │
         │─────────────────────────│
         │+ setProximo(h: Handler) │
         │+ processar(p: Pedido)   │
         └────────────┬────────────┘
                      │ extends
       ┌──────────────┼────────────────┐
       │              │                │             │
┌──────┴───────┐ ┌────┴──────────┐ ┌──┴──────────┐ ┌┴────────────┐
│  Validacao   │ │  Pagamento    │ │   Estoque   │ │   Envio     │
│  Handler     │ │  Handler      │ │   Handler   │ │   Handler   │
│──────────────│ │───────────────│ │─────────────│ │─────────────│
│+processar()  │ │+processar()   │ │+processar() │ │+processar() │
└──────────────┘ └───────────────┘ └─────────────┘ └─────────────┘

  Cadeia:
  validacao ──► pagamento ──► estoque ──► envio

         ┌──────────────────┐
         │      Pedido      │
         │──────────────────│
         │- produto: String │
         │- valor: double   │
         │- emEstoque: bool │
         │──────────────────│
         │+ getProduto()    │
         │+ getValor()      │
         │+ isEmEstoque()   │
         └──────────────────┘
```

---

## 9. Implementação em Java

### Command.java

```java
/**
 * Interface que define o contrato para todos os comandos do sistema.
 * Cada ação do sistema deve implementar esta interface.
 */
public interface Command {
    void executar();
}
```

---

### Pedido.java

```java
/**
 * Objeto que representa um pedido da loja virtual.
 * É passado pela cadeia de responsabilidade para ser processado.
 */
public class Pedido {
    private String produto;
    private double valor;
    private boolean emEstoque;

    public Pedido(String produto, double valor, boolean emEstoque) {
        this.produto = produto;
        this.valor = valor;
        this.emEstoque = emEstoque;
    }

    public String getProduto() { return produto; }
    public double getValor()   { return valor; }
    public boolean isEmEstoque() { return emEstoque; }
}
```

---

### PedidoReceiver.java

```java
/**
 * Receiver: contém a lógica real de cada ação sobre o pedido.
 * Os ConcreteCommands delegam a execução para esta classe.
 */
public class PedidoReceiver {
    private String nomeProduto;

    public PedidoReceiver(String nomeProduto) {
        this.nomeProduto = nomeProduto;
    }

    public void criarPedido() {
        System.out.println("[Receiver] Pedido criado para: " + nomeProduto);
    }

    public void cancelarPedido() {
        System.out.println("[Receiver] Pedido cancelado para: " + nomeProduto);
    }

    public void finalizarPedido() {
        System.out.println("[Receiver] Pedido finalizado manualmente para: " + nomeProduto);
    }
}
```

---

### CriarPedidoCommand.java

```java
/**
 * ConcreteCommand: encapsula a ação de criar um pedido.
 * Delega a execução ao PedidoReceiver.
 */
public class CriarPedidoCommand implements Command {
    private PedidoReceiver receiver;

    public CriarPedidoCommand(PedidoReceiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void executar() {
        receiver.criarPedido();
    }
}
```

---

### CancelarPedidoCommand.java

```java
/**
 * ConcreteCommand: encapsula a ação de cancelar um pedido.
 */
public class CancelarPedidoCommand implements Command {
    private PedidoReceiver receiver;

    public CancelarPedidoCommand(PedidoReceiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void executar() {
        receiver.cancelarPedido();
    }
}
```

---

### FinalizarPedidoCommand.java

```java
/**
 * ConcreteCommand: encapsula a ação de finalizar um pedido manualmente.
 */
public class FinalizarPedidoCommand implements Command {
    private PedidoReceiver receiver;

    public FinalizarPedidoCommand(PedidoReceiver receiver) {
        this.receiver = receiver;
    }

    @Override
    public void executar() {
        receiver.finalizarPedido();
    }
}
```

---

### BotaoInvoker.java

```java
import java.util.ArrayList;
import java.util.List;

/**
 * Invoker: armazena e dispara comandos.
 * Não conhece a implementação de nenhum comando — apenas os executa.
 */
public class BotaoInvoker {
    private List<Command> historico = new ArrayList<>();

    public void executarComando(Command comando) {
        historico.add(comando);
        comando.executar();
    }

    public void exibirHistorico() {
        System.out.println("[Invoker] Historico: " + historico.size() + " acao(oes) executada(s).");
    }
}
```

---

### Handler.java

```java
/**
 * Handler abstrato: define a interface da cadeia e mantém referência ao próximo handler.
 */
public abstract class Handler {
    protected Handler proximo;

    public void setProximo(Handler proximo) {
        this.proximo = proximo;
    }

    public abstract void processar(Pedido pedido);
}
```

---

### ValidacaoHandler.java

```java
/**
 * ConcreteHandler: valida se o pedido contém informações básicas obrigatórias.
 */
public class ValidacaoHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        if (pedido.getProduto() == null || pedido.getProduto().isEmpty()) {
            System.out.println("[Validacao] ERRO: Produto nao informado. Pedido bloqueado.");
            return;
        }
        System.out.println("[Validacao] OK: Pedido validado com sucesso.");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
```

---

### PagamentoHandler.java

```java
/**
 * ConcreteHandler: verifica se o valor do pedido é válido e aprova o pagamento.
 */
public class PagamentoHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        if (pedido.getValor() <= 0) {
            System.out.println("[Pagamento] ERRO: Valor invalido (R$ " + pedido.getValor() + "). Pedido bloqueado.");
            return;
        }
        System.out.println("[Pagamento] OK: Pagamento de R$ " + pedido.getValor() + " aprovado.");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
```

---

### EstoqueHandler.java

```java
/**
 * ConcreteHandler: verifica disponibilidade do produto em estoque.
 */
public class EstoqueHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        if (!pedido.isEmEstoque()) {
            System.out.println("[Estoque] ERRO: Produto '" + pedido.getProduto() + "' fora de estoque. Pedido bloqueado.");
            return;
        }
        System.out.println("[Estoque] OK: Produto reservado no estoque.");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
```

---

### EnvioHandler.java

```java
/**
 * ConcreteHandler: etapa final da cadeia — confirma o envio ao cliente.
 */
public class EnvioHandler extends Handler {
    @Override
    public void processar(Pedido pedido) {
        System.out.println("[Envio] OK: Pedido de '" + pedido.getProduto() + "' enviado ao cliente com sucesso!");
        if (proximo != null) {
            proximo.processar(pedido);
        }
    }
}
```

---

### Main.java

```java
/**
 * Client: monta a estrutura, instancia os objetos e demonstra o funcionamento
 * dos padrões Command e Chain of Responsibility integrados.
 */
public class Main {
    public static void main(String[] args) {

        System.out.println("==========================================");
        System.out.println("   SHOPFLOW - SISTEMA DE PEDIDOS");
        System.out.println("==========================================");
        System.out.println();

        // =============================================
        // PADRÃO COMMAND
        // =============================================
        System.out.println("--- [ PADRAO COMMAND ] ---");
        System.out.println();

        // Receiver: sabe como executar as ações
        PedidoReceiver receiver = new PedidoReceiver("Notebook Dell Inspiron");

        // Invoker: dispara comandos sem saber o que eles fazem
        BotaoInvoker invoker = new BotaoInvoker();

        // Client cria os comandos e os envia ao invoker
        Command criar    = new CriarPedidoCommand(receiver);
        Command cancelar = new CancelarPedidoCommand(receiver);
        Command finalizar = new FinalizarPedidoCommand(receiver);

        invoker.executarComando(criar);
        invoker.executarComando(cancelar);
        invoker.executarComando(finalizar);
        invoker.exibirHistorico();

        System.out.println();

        // =============================================
        // PADRÃO CHAIN OF RESPONSIBILITY
        // =============================================
        System.out.println("--- [ PADRAO CHAIN OF RESPONSIBILITY ] ---");
        System.out.println();

        // Montando a cadeia: validacao -> pagamento -> estoque -> envio
        Handler validacao = new ValidacaoHandler();
        Handler pagamento = new PagamentoHandler();
        Handler estoque   = new EstoqueHandler();
        Handler envio     = new EnvioHandler();

        validacao.setProximo(pagamento);
        pagamento.setProximo(estoque);
        estoque.setProximo(envio);

        // Cenário 1: pedido completamente válido
        System.out.println(">> Cenario 1: Pedido valido");
        Pedido pedido1 = new Pedido("Notebook Dell Inspiron", 3500.00, true);
        validacao.processar(pedido1);

        System.out.println();

        // Cenário 2: produto fora de estoque
        System.out.println(">> Cenario 2: Produto fora de estoque");
        Pedido pedido2 = new Pedido("Monitor LG 27 polegadas", 1200.00, false);
        validacao.processar(pedido2);

        System.out.println();

        // Cenário 3: valor inválido
        System.out.println(">> Cenario 3: Valor invalido");
        Pedido pedido3 = new Pedido("Teclado Mecanico", -50.00, true);
        validacao.processar(pedido3);

        System.out.println();

        // Cenário 4: produto não informado
        System.out.println(">> Cenario 4: Produto nao informado");
        Pedido pedido4 = new Pedido("", 200.00, true);
        validacao.processar(pedido4);

        System.out.println();
        System.out.println("==========================================");
        System.out.println("   FIM DA EXECUCAO");
        System.out.println("==========================================");
    }
}
```

---

## 10. Saída Esperada

```
==========================================
   SHOPFLOW - SISTEMA DE PEDIDOS
==========================================

--- [ PADRAO COMMAND ] ---

[Receiver] Pedido criado para: Notebook Dell Inspiron
[Receiver] Pedido cancelado para: Notebook Dell Inspiron
[Receiver] Pedido finalizado manualmente para: Notebook Dell Inspiron
[Invoker] Historico: 3 acao(oes) executada(s).

--- [ PADRAO CHAIN OF RESPONSIBILITY ] ---

>> Cenario 1: Pedido valido
[Validacao] OK: Pedido validado com sucesso.
[Pagamento] OK: Pagamento de R$ 3500.0 aprovado.
[Estoque] OK: Produto reservado no estoque.
[Envio] OK: Pedido de 'Notebook Dell Inspiron' enviado ao cliente com sucesso!

>> Cenario 2: Produto fora de estoque
[Validacao] OK: Pedido validado com sucesso.
[Pagamento] OK: Pagamento de R$ 1200.0 aprovado.
[Estoque] ERRO: Produto 'Monitor LG 27 polegadas' fora de estoque. Pedido bloqueado.

>> Cenario 3: Valor invalido
[Validacao] OK: Pedido validado com sucesso.
[Pagamento] ERRO: Valor invalido (R$ -50.0). Pedido bloqueado.

>> Cenario 4: Produto nao informado
[Validacao] ERRO: Produto nao informado. Pedido bloqueado.

==========================================
   FIM DA EXECUCAO
==========================================
```

---

## 11. Conclusão

Trabalhar com os padrões Command e Chain of Responsibility foi uma experiência que mudou bastante a forma como enxergo o desenvolvimento de sistemas. Antes de estudar esses padrões, seria muito natural resolver o problema da loja virtual jogando toda a lógica em uma única classe ou método. Funcionaria? Sim, para um projeto pequeno. Mas e quando o sistema crescer? E quando precisar adicionar uma etapa de verificação antifraude no fluxo do pedido? Ou um novo botão de ação na interface? Sem os padrões, cada mudança dessas viraria uma dor de cabeça.

O Command mostrou algo que parece simples mas é poderoso: transformar ações em objetos. Essa ideia de encapsular uma requisição como um objeto próprio libera o sistema de um acoplamento que, muitas vezes, nem percebemos que estamos criando. O `BotaoInvoker` do nosso sistema não sabe se está criando, cancelando ou finalizando um pedido — e isso é exatamente o que queremos. Cada vez que um novo tipo de ação surgir, basta criar uma classe que implemente `Command`. O restante do sistema não precisa nem saber que ela existe.

O Chain of Responsibility, por sua vez, trouxe clareza ao fluxo de processamento. Em vez de uma sequência confusa de `if/else` espalhados pela lógica principal, cada etapa do processamento virou uma classe com responsabilidade única e bem definida. A cadeia é montada de forma declarativa no `Main`, e qualquer handler pode ser adicionado, removido ou reordenado sem tocar nas classes já existentes.

Outro ponto que ficou evidente é a importância do **baixo acoplamento**. Nos dois padrões, os objetos se comunicam por meio de interfaces ou classes abstratas, nunca por dependências diretas entre implementações concretas. Isso torna o sistema muito mais fácil de testar, porque cada peça pode ser verificada isoladamente.

Em resumo, o que essa atividade reforçou é que bons padrões de projeto não tornam o código mais complicado — pelo contrário, eles revelam a estrutura natural do problema e organizam o código de um jeito que faz sentido tanto para quem escreve hoje quanto para quem vai manter amanhã. Design Patterns não são receitas para seguir cegamente; são vocabulário compartilhado e conhecimento acumulado de engenheiros que já resolveram esses problemas antes de nós.
