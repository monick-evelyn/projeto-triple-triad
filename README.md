<div align="center">

# 🃏 Jogo Triple Triad 🃏

### Versão com interface gráfica em JavaFX

Projeto desenvolvido em Java para a disciplina de **Paradigmas de Programação** (UEPB).

[![Java 17+](https://img.shields.io/badge/Java-17%2B-ED8B00?logo=openjdk&logoColor=white)](https://www.oracle.com/java/)
[![GitHub repository](https://img.shields.io/badge/GitHub-projeto--triple--triad-181717?logo=github)](https://github.com/monick-evelyn/projeto-triple-triad)
</div>

## ✨ Sobre o projeto

Implementação jogável de **Triple Triad** (inspirado em Final Fantasy VIII) para dois jogadores no mesmo computador. A partida acontece em um tabuleiro 3×3, e os valores das cartas determinam as capturas.

- **Unidade 1:** versão em terminal, com a lógica orientada a objetos.
- **Unidade 2:** a mesma lógica, agora com interface gráfica em **JavaFX** e programação orientada a eventos.

| 🎓 Componente curricular | 👩‍🎓 Curso |
| --- | --- |
| Paradigmas de Programação | Bacharelado em Ciência da Computação |

**Equipe:** 
- Monick Évelyn Soares Nóbrega de Araújo
- Clarissa Sousa Gomes

## 🎮 Como jogar

1. No menu, escolha **Iniciar jogo** e digite o nome dos dois jogadores.
2. O jogo sorteia quem começa. Cada jogador tem 5 cartas e 5 pontos.
3. Na sua vez, clique em **"Sou (seu nome), mostrar minha mão"**.
4. Clique em uma carta da sua mão e depois em uma casa vazia do tabuleiro.
5. A dica abaixo do título informa as regras ativadas e quantas cartas foram capturadas.
6. Cada captura vale 1 ponto. A carta capturada muda para a cor de quem a capturou.
7. Ao preencher o tabuleiro, clique em **Ver resultado**. Vence quem tiver mais pontos. Pontuação igual é empate.

A cor azul é do Jogador 1 e a vermelha é do Jogador 2. O valor **A** nas cartas vale 10.

### Regras implementadas

| Regra | Descrição |
| --- | --- |
| **Básica** | A carta jogada captura a vizinha adversária se o seu lado encostado for maior. |
| **Same** | Captura quando dois ou mais lados encostados têm valores iguais aos das cartas adversárias. |
| **Plus** | Captura quando duas ou mais somas dos lados encostados são iguais. |
| **Combo** | As cartas capturadas por Same ou Plus capturam outras em cadeia, pela regra básica. |
| **Three Open** | Três cartas de cada mão ficam visíveis para o adversário. |

## 🚀 Como executar

Requisitos: **JDK 21** e acesso à internet na primeira execução (o Maven baixa o JavaFX).

Na raiz do projeto:

```bash
# Linux / macOS
./mvnw clean javafx:run

# Windows
mvnw.cmd clean javafx:run
```

No Eclipse: botão direito no projeto → **Run As → Maven build...** → Goals: `clean javafx:run`.

### Testes da lógica

```bash
./mvnw compile
java -cp target/classes test.TodosOsTestes
```

## 🗂️ Estrutura

```
src/main/java
├── modelo/      Carta, Celula, Direcao, Jogador, Tabuleiro
├── regras/      RegraBasica, RegraSame, RegraPlus, RegraCombo, MotorDeCaptura
├── jogo/        Jogo, ConfiguracoesRegras
├── dados/       LeitorCSV
├── ui/          Telas JavaFX (Menu, Cadastro, Partida, Resultado, Regras),
│                CartaView, MaoView, TabuleiroView, Navegador
├── principal/   Main
└── test/        Testes da lógica
src/main/resources
├── cards.csv        Cartas (id, nome, valores)
├── cardsImages/     Imagens das cartas (NNN.png, ligadas pelo id)
└── jogo.css         Estilos da interface
```

A lógica (`modelo`, `regras`, `jogo`) não depende da interface. A camada `ui` apenas chama `Jogo.jogar(carta, posição)` em resposta aos cliques e redesenha a tela a partir do estado do jogo.

## 🧩 Paradigmas aplicados

### Programação orientada a objetos (Unidade 1 e Unidade 2)

O domínio do jogo é modelado por classes com responsabilidades separadas:

| Conceito | Onde aparece |
| --- | --- |
| **Encapsulamento** | Atributos privados em `Carta`, `Jogador`, `Celula`, `Tabuleiro` e `Jogo`, acessados por métodos como `getMao()`, que devolve uma cópia não modificável. |
| **Abstração** | `Carta`, `Celula`, `Tabuleiro` e `Jogador` representam elementos reais do jogo. `Jogo` coordena a partida. |
| **Polimorfismo e interface** | A interface `Regra` define `capturas(...)` e `getNome()`. `RegraBasica`, `RegraSame` e `RegraPlus` a implementam, e o `MotorDeCaptura` percorre a lista de regras sem saber qual é cada uma. |
| **Composição** | `Jogo` possui `Tabuleiro`, dois `Jogador` e um `MotorDeCaptura`. O `Tabuleiro` possui nove `Celula`. |
| **Configuração por objeto** | `ConfiguracoesRegras` liga e desliga Same, Plus, Combo e Three Open, e o motor lê essa configuração para decidir quais regras usar. |

### Programação orientada a eventos (Unidade 2)

Na Unidade 1, o programa controlava o fluxo: um laço `while` pedia a carta e a casa pelo terminal. Na Unidade 2, **o usuário controla o fluxo** e o programa reage aos eventos da interface JavaFX:

| Evento | Tratamento |
| --- | --- |
| Clique em botão (`setOnAction`) | Navegação entre telas, "mostrar minha mão", "Ver resultado", "Jogar novamente". |
| Clique em carta (`setOnMouseClicked`) | `PartidaView.aoClicarCarta` guarda a carta escolhida e destaca a seleção. |
| Clique em casa do tabuleiro (`setOnMouseClicked`) | `TabuleiroView` avisa a posição por um `IntConsumer`, e a `PartidaView` chama `jogo.jogar(carta, posição)`. Casas ocupadas são ignoradas. |
| Mudança de texto (`textProperty`) | `CadastroView` mantém o botão "Iniciar partida" desabilitado, via `disableProperty().bind(...)`, até os dois nomes estarem preenchidos. |

Depois de cada evento, a tela chama `atualizar()`, que redesenha tabuleiro, mãos, placar e dica a partir do estado do `Jogo`.

### Separação entre lógica e interface

O `Jogo` não conhece JavaFX nem terminal. Ele oferece `iniciar()`, `jogar(indiceCarta, posicao)` e `terminou()`, e a camada `ui` apenas chama esses métodos. Por isso as mesmas regras da Unidade 1 funcionam na interface gráfica sem reescrita, e os testes de `src/main/java/test` rodam sem abrir janela.

| Camada | Pacotes | Responsabilidade |
| --- | --- | --- |
| Modelo e regras | `modelo`, `regras`, `jogo` | Estado da partida e capturas. |
| Dados | `dados` | Leitura do `cards.csv`. |
| Interface | `ui`, `principal` | Telas, eventos e estilo (`jogo.css`). |

### Estilo e layout

A aparência fica em CSS (`jogo.css`) e as telas usam os layouts `BorderPane`, `GridPane`, `HBox`, `VBox` e `StackPane`. A cor de cada carta (dono) é controlada por pseudo-classes (`:jogador1`, `:jogador2`) ligadas e desligadas no código.

## 👩‍💻 Contribuidoras

| Monick Évelyn Soares Nóbrega de Araújo | Clarissa Sousa Gomes |
| --- | --- |
| [![GitHub](https://img.shields.io/badge/GitHub-monick--evelyn-181717?logo=github)](https://github.com/monick-evelyn) [![LinkedIn](https://img.shields.io/badge/LinkedIn-Monick-0A66C2?logo=linkedin&logoColor=white)](https://www.linkedin.com/in/monickevelyn) [![Instagram](https://img.shields.io/badge/Instagram-monii.tech-E4405F?logo=instagram&logoColor=white)](https://www.instagram.com/monii.tech) [![E-mail](https://img.shields.io/badge/E--mail-contato-EA4335?logo=gmail&logoColor=white)](mailto:monick.evelyn.tech@gmail.com) | [![GitHub](https://img.shields.io/badge/GitHub-Clarissagomess-181717?logo=github)](https://github.com/Clarissagomess) [![LinkedIn](https://img.shields.io/badge/LinkedIn-Clarissa-0A66C2?logo=linkedin&logoColor=white)](https://www.linkedin.com/in/clarissasousagomes/) [![E-mail](https://img.shields.io/badge/E--mail-contato-EA4335?logo=gmail&logoColor=white)](mailto:clarissasousags@gmail.com) |

## 🔗 Repositório

<div align="center">

[![GitHub repository](https://img.shields.io/badge/GitHub-projeto--triple--triad-181717?logo=github)](https://github.com/monick-evelyn/projeto-triple-triad)

</div>

## 💜 Obrigada!

<div align="center">

### Agradecemos por chegar até aqui! Bom jogo ✨

</div>
