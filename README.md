<div align="center">

# ⭕ Jogo da Velha ❌

### Jogo da velha para dois jogadores, em Java puro, rodando no console.

![Java](https://img.shields.io/badge/Java-17%2B-f89820?style=for-the-badge&logo=openjdk&logoColor=white)
![JUnit](https://img.shields.io/badge/testes-JUnit-25A162?style=for-the-badge&logo=junit5&logoColor=white)
![IntelliJ](https://img.shields.io/badge/IntelliJ%20IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Status](https://img.shields.io/badge/status-funcionando-3fb950?style=for-the-badge)

[![testes](https://github.com/sangaletti35-ops/jogo-da-velha/actions/workflows/testes.yml/badge.svg)](https://github.com/sangaletti35-ops/jogo-da-velha/actions/workflows/testes.yml)

</div>

---

## 🎯 Sobre

Projeto de estudo escrito em **Java puro** — sem bibliotecas externas, sem framework. O tabuleiro é uma matriz `String[3][3]`, a partida roda em um laço `do-while` e o código fica dividido em três classes: `Main` chama, `Game` conversa com os jogadores e `Tabuleiro` guarda as regras.

O repositório foi versionado desde a primeira tela desenhada, então o histórico de commits mostra o projeto crescendo passo a passo.

---

## ▶️ Como executar

Precisa do **Java 17 ou mais novo**.

**Só com o Java:**

```bash
git clone https://github.com/sangaletti35-ops/jogo-da-velha.git
cd jogo-da-velha/src
javac *.java
java Main
```

**Com Maven** (também roda os testes; não precisa instalar o Maven):

```bash
./mvnw verify                        # no Windows: mvnw.cmd verify
java -jar target/jogo-da-velha.jar
```

Jogue informando **linha** e **coluna**, de `0` a `2`. O `x` começa.

```text
      0     1     2
   ┌─────┬─────┬─────┐
 0 │  x  │  o  │  x  │
   ├─────┼─────┼─────┤
 1 │     │  o  │     │
   ├─────┼─────┼─────┤
 2 │  x  │     │     │
   └─────┴─────┴─────┘
```

---

## 🧠 Como o código funciona

### 1. O tabuleiro guarda as regras

A classe `Tabuleiro` cuida das nove casas, das jogadas aceitas, da vitória e do empate. Ela não lê o teclado nem escreve na tela, e é isso que permite testá-la automaticamente. O construtor roda dois laços aninhados para deixar as nove casas vazias.

```java
private final String[][] casas = new String[3][3];

public Tabuleiro() {
    for (int linha = 0; linha < 3; linha++) {
        for (int coluna = 0; coluna < 3; coluna++) {
            casas[linha][coluna] = VAZIO;
        }
    }
}
```

> 💡 Casa vazia é um **espaço** (`VAZIO = " "`), não uma String vazia: assim o desenho do tabuleiro fica alinhado mesmo antes da primeira jogada.

### 2. A partida é um laço que só para quando acaba

`executar()` é o coração do jogo: desenha, troca o jogador, pede a jogada e verifica o resultado — repetindo até alguém vencer ou dar velha.

```java
do {
    tela();
    verificarjogador();
    jogadas();
    verificarPartida();
} while (parada != 0);
```

A variável `parada` começa em `1` e só vira `0` quando a partida termina.

### 3. A tela é desenhada a partir do tabuleiro

Nada é guardado como texto pronto: cada linha impressa é montada na hora, lendo as casas.

```java
for (int linha = 0; linha < 3; linha++) {
    saida.println(" " + linha + " │  " + tabuleiro.casa(linha, 0) + "  │  "
            + tabuleiro.casa(linha, 1) + "  │  " + tabuleiro.casa(linha, 2) + "  │");
    saida.println(linha < 2 ? separador : base);
}
```

Os índices aparecem na borda justamente para o jogador saber o que digitar.

### 4. A vez alterna a cada rodada

Um único inteiro resolve: `0` é a vez do círculo, `1` é a vez do xis.

```java
private void verificarjogador() {
    if (jogador == 0) {
        jogador = 1;
    } else {
        jogador = 0;
    }
}
```

### 5. A jogada só é aceita se for válida

Primeiro, `lerPosicao` só aceita `0`, `1` ou `2` — letras e números fora do tabuleiro são recusados sem quebrar o programa. Depois, o tabuleiro só aceita a jogada se a casa estiver livre:

```java
public boolean marcar(int linha, int coluna, String simbolo) {
    // ...
    if (!casas[linha][coluna].equals(VAZIO)) {
        return false;
    }
    casas[linha][coluna] = simbolo;
    jogadas++;
    return true;
}
```

Se a casa estiver ocupada, o jogo avisa e pede outra jogada.

> ⚠️ Repare no `.equals(VAZIO)`. Em `String`, o `==` compara se são **o mesmo objeto na memória**, não se o texto é igual. Usar `==` aqui é o erro que compila, roda, e às vezes funciona por acidente.

### 6. A vitória é procurada em três frentes

Linhas e colunas são varridas com um `for`; as diagonais são testadas diretamente. Em todos os casos a pergunta é a mesma: três iguais e não vazias?

```java
for (int i = 0; i < 3; i++) {
    if (tresIguais(casas[i][0], casas[i][1], casas[i][2])) {
        return casas[i][0]; // linha i
    }
    if (tresIguais(casas[0][i], casas[1][i], casas[2][i])) {
        return casas[0][i]; // coluna i
    }
}
```

O método devolve o símbolo do vencedor assim que encontra a primeira vitória, então ela é anunciada uma única vez — mesmo quando uma jogada fecha uma linha e uma coluna ao mesmo tempo. Se ninguém venceu e as nove casas foram preenchidas, `estaCheio()` denuncia o empate:

```java
if (tabuleiro.vencedor() != null) {
    // anuncia quem venceu
} else if (tabuleiro.estaCheio()) {
    saida.println("Deu velha!");
}
```

---

## 🧪 Testes

São **34 testes automatizados** com JUnit, que rodam a cada push no GitHub Actions, no Java 17 e no 25:

```bash
./mvnw test
```

| Arquivo | O que testa |
|---|---|
| `test/TabuleiroTest.java` | As regras: casa ocupada, posição fora do tabuleiro, vitória em cada linha, coluna e diagonal, velha e vitória na nona jogada |
| `test/GameTest.java` | Partidas inteiras, simulando o teclado e conferindo o que aparece na tela |

Para conseguir testar a partida sem ninguém digitando, o `Game` recebe a entrada e a saída no construtor: no jogo de verdade são o teclado e o console; nos testes, um texto com as jogadas e uma "tela" que o teste consegue ler.

### 🐛 Bugs corrigidos (e os testes que impedem que voltem)

| Bug | Como aparecia | Teste |
|---|---|---|
| `main` sem `public` | No Java 17 e 21 o jogo nem abria: *"Main method not found"* | `mainPublico` |
| Print de depuração | Um `0` ou `1` solto na tela a cada jogada | `semPrintDeDepuracao` |
| Vitória dupla | Fechar linha e coluna na mesma jogada mostrava *"Ana venceu..."* e, em seguida, *"Anavenceu..."* | `vitoriaDupla` |
| Nomes colados no empate | *"AnaBiaempataram!"* | `nomesSeparadosNoEmpate` |

---

## 🔄 O fluxo completo

```mermaid
flowchart TD
    A["Inicio"] --> B["Preenche as 9 celulas com espaco"]
    B --> C["Exibe o tabuleiro"]
    C --> D["Alterna o jogador"]
    D --> E["Le linha e coluna"]
    E --> F{"Indice valido e celula livre?"}
    F -->|Nao| G["Tente novamente"]
    G --> E
    F -->|Sim| H["Marca x ou o e conta a jogada"]
    H --> I{"Tres iguais?"}
    I -->|Sim| J["Anuncia o vencedor"]
    I -->|Nao| K{"Nove jogadas?"}
    K -->|Sim| L["Deu velha"]
    K -->|Nao| C
```

---

## 🗺️ Roadmap

- [x] Desenhar o tabuleiro a partir da matriz
- [x] Ler a jogada do usuário
- [x] Validar índice e célula ocupada
- [x] Alternar entre os jogadores
- [x] Detectar vitória em linha, coluna e diagonais
- [x] Detectar empate
- [x] Tratar entrada não numérica sem quebrar o programa
- [x] Testes automatizados e integração contínua
- [ ] Perguntar se querem jogar de novo
- [ ] Modo contra o computador
- [ ] Interface gráfica com Swing

---

<div align="center">

**Maurício Sangaletti**
Técnico em Desenvolvimento de Sistemas — SENAI

[![GitHub](https://img.shields.io/badge/GitHub-sangaletti35--ops-181717?style=for-the-badge&logo=github&logoColor=white)](https://github.com/sangaletti35-ops)

*O jogo acabou. O código continua.*

</div>
