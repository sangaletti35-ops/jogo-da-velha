<div align="center">

# ⭕ Jogo da Velha ❌

### Jogo da velha para dois jogadores, em Java puro, rodando no console.

![Java](https://img.shields.io/badge/Java-25-f89820?style=for-the-badge&logo=openjdk&logoColor=white)
![IntelliJ](https://img.shields.io/badge/IntelliJ%20IDEA-000000?style=for-the-badge&logo=intellijidea&logoColor=white)
![Status](https://img.shields.io/badge/status-funcionando-3fb950?style=for-the-badge)

</div>

---

## 🎯 Sobre

Projeto de estudo escrito em **Java puro** — sem bibliotecas externas, sem framework. O tabuleiro é uma matriz `String[3][3]`, a partida roda em um laço `do-while` e toda a lógica cabe em duas classes: `Main` chama, `Game` joga.

O repositório foi versionado desde a primeira tela desenhada, então o histórico de commits mostra o projeto crescendo passo a passo.

---

## ▶️ Como executar

```bash
git clone https://github.com/sangaletti35-ops/jogo-da-velha.git
cd jogo-da-velha/src
javac Main.java Game.java
java Main
```

Jogue informando **linha** e **coluna**, de `0` a `2`. O `x` começa.

```text
   0   1   2
 0 x | o | x
 1   | o |
 2 x |   |
```

---

## 🧠 Como o código funciona

### 1. O tabuleiro é uma matriz de texto

Cada célula guarda `" "` quando está livre, ou `"x"` / `"o"` quando foi jogada. O construtor roda dois laços aninhados para deixar as nove casas vazias.

```java
String[][] tabuleiro = new String[3][3];

public Game() {
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            tabuleiro[i][j] = " ";
        }
    }
}
```

> 💡 Célula vazia é um **espaço**, não uma String vazia. Por isso o tabuleiro recém-criado parece ter duas colunas: as três estão lá, separadas por duas barras, só que invisíveis.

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

### 3. A tela é desenhada a partir da matriz

Nada é guardado como texto pronto: cada linha impressa é montada na hora, lendo as células.

```java
System.out.println("   0   1   2");
System.out.println(" 0 " + tabuleiro[0][0] + " | " + tabuleiro[0][1] + " | " + tabuleiro[0][2]);
```

Os índices aparecem na borda justamente para o jogador saber o que digitar.

### 4. A vez alterna a cada rodada

Um único inteiro resolve: `0` é a vez do círculo, `1` é a vez do xis.

```java
public int verificarjogador() {
    if (jogador == 0) {
        jogador = 1;
    } else {
        jogador = 0;
    }
    return jogador;
}
```

### 5. A jogada só é aceita se for válida

O laço só libera a vez quando as três condições passam: linha dentro do intervalo, coluna dentro do intervalo e célula livre.

```java
if (linha_jogada >= 0 && linha_jogada < 3 &&
        coluna_jogada >= 0 && coluna_jogada < 3 &&
        tabuleiro[linha_jogada][coluna_jogada].equals(" ")) {

    preencherTabela(linha_jogada, coluna_jogada);
    contagem++;
    break;
} else {
    System.out.println("Tente novamente!");
}
```

> ⚠️ Repare no `.equals(" ")`. Em `String`, o `==` compara se são **o mesmo objeto na memória**, não se o texto é igual. Usar `==` aqui é o erro que compila, roda, e às vezes funciona por acidente.

### 6. A vitória é procurada em três frentes

Linhas e colunas são varridas com um `for`; as diagonais são testadas diretamente. Em todos os casos a pergunta é a mesma: três iguais e não vazias?

```java
// linhas
for (int i = 0; i < 3; i++) {
    if (tabuleiro[i][0].equals(tabuleiro[i][1]) &&
        tabuleiro[i][0].equals(tabuleiro[i][2]) &&
        !tabuleiro[i][0].equals(" ")) {
        // alguém venceu
    }
}
```

E se ninguém venceu depois das nove casas preenchidas, `contagem` denuncia o empate:

```java
if (parada != 0 && contagem == 9) {
    System.out.println("Deu velha!");
    parada = 0;
}
```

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
- [ ] Tratar entrada não numérica sem quebrar o programa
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
