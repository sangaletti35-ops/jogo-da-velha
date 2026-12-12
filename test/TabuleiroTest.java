import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

@DisplayName("Tabuleiro (regras do jogo)")
class TabuleiroTest {

    private final Tabuleiro tabuleiro = new Tabuleiro();

    /**
     * Faz as jogadas em sequência, alternando x, o, x, o... como numa partida.
     * Cada par de números é uma jogada: linha, coluna.
     */
    private void jogar(int... posicoes) {
        for (int i = 0; i < posicoes.length; i += 2) {
            String simbolo = (i / 2) % 2 == 0 ? Tabuleiro.X : Tabuleiro.O;
            assertTrue(tabuleiro.marcar(posicoes[i], posicoes[i + 1], simbolo),
                    "jogada recusada em " + posicoes[i] + "," + posicoes[i + 1]);
        }
    }

    @Nested
    @DisplayName("ao começar")
    class AoComecar {

        @Test
        @DisplayName("as nove casas estão vazias")
        void casasVazias() {
            for (int linha = 0; linha < 3; linha++) {
                for (int coluna = 0; coluna < 3; coluna++) {
                    assertEquals(Tabuleiro.VAZIO, tabuleiro.casa(linha, coluna));
                }
            }
        }

        @Test
        @DisplayName("não há vencedor e o tabuleiro não está cheio")
        void semVencedor() {
            assertNull(tabuleiro.vencedor());
            assertFalse(tabuleiro.estaCheio());
        }
    }

    @Nested
    @DisplayName("ao marcar uma casa")
    class AoMarcar {

        @Test
        @DisplayName("casa livre: aceita a jogada")
        void casaLivre() {
            assertTrue(tabuleiro.marcar(1, 1, Tabuleiro.X));
            assertEquals(Tabuleiro.X, tabuleiro.casa(1, 1));
        }

        @Test
        @DisplayName("casa ocupada: recusa a jogada e não muda nada")
        void casaOcupada() {
            tabuleiro.marcar(1, 1, Tabuleiro.X);

            assertFalse(tabuleiro.marcar(1, 1, Tabuleiro.O));
            assertEquals(Tabuleiro.X, tabuleiro.casa(1, 1));
        }

        @ParameterizedTest(name = "posição {0},{1}")
        @CsvSource({"-1, 0", "3, 0", "0, -1", "0, 3"})
        @DisplayName("posição fora do tabuleiro é erro de programação")
        void foraDoTabuleiro(int linha, int coluna) {
            assertThrows(IllegalArgumentException.class,
                    () -> tabuleiro.marcar(linha, coluna, Tabuleiro.X));
        }

        @ParameterizedTest(name = "símbolo \"{0}\"")
        @NullAndEmptySource
        @ValueSource(strings = {"X", "0", "z"})
        @DisplayName("só aceita os símbolos x e o")
        void simboloInvalido(String simbolo) {
            assertThrows(IllegalArgumentException.class, () -> tabuleiro.marcar(0, 0, simbolo));
        }
    }

    @Nested
    @DisplayName("vitória")
    class Vitoria {

        @ParameterizedTest(name = "na linha {0}")
        @ValueSource(ints = {0, 1, 2})
        @DisplayName("três iguais numa linha")
        void emLinha(int linha) {
            int outra = (linha + 1) % 3;
            jogar(linha, 0, outra, 0, linha, 1, outra, 1, linha, 2);

            assertEquals(Tabuleiro.X, tabuleiro.vencedor());
        }

        @ParameterizedTest(name = "na coluna {0}")
        @ValueSource(ints = {0, 1, 2})
        @DisplayName("três iguais numa coluna")
        void emColuna(int coluna) {
            int outra = (coluna + 1) % 3;
            jogar(0, coluna, 0, outra, 1, coluna, 1, outra, 2, coluna);

            assertEquals(Tabuleiro.X, tabuleiro.vencedor());
        }

        @Test
        @DisplayName("três iguais na diagonal principal")
        void diagonalPrincipal() {
            jogar(0, 0, 0, 1, 1, 1, 0, 2, 2, 2);

            assertEquals(Tabuleiro.X, tabuleiro.vencedor());
        }

        @Test
        @DisplayName("três iguais na diagonal secundária")
        void diagonalSecundaria() {
            jogar(2, 0, 0, 0, 1, 1, 0, 1, 0, 2);

            assertEquals(Tabuleiro.X, tabuleiro.vencedor());
        }

        @Test
        @DisplayName("o segundo jogador (o) também pode vencer")
        void bolinhaVence() {
            jogar(0, 0, 1, 0, 0, 1, 1, 1, 2, 2, 1, 2);

            assertEquals(Tabuleiro.O, tabuleiro.vencedor());
        }

        @Test
        @DisplayName("três casas marcadas, mas com símbolos diferentes, não é vitória")
        void simbolosDiferentes() {
            jogar(0, 0, 0, 1, 0, 2);

            assertNull(tabuleiro.vencedor());
        }

        @Test
        @DisplayName("vencer na nona jogada é vitória, não velha")
        void vitoriaComTabuleiroCheio() {
            //a última jogada (0,0) fecha a linha 0 e a coluna 0 ao mesmo tempo
            jogar(0, 1, 1, 1, 0, 2, 2, 2, 1, 0, 2, 1, 2, 0, 1, 2, 0, 0);

            assertEquals(Tabuleiro.X, tabuleiro.vencedor());
            assertTrue(tabuleiro.estaCheio());
        }
    }

    @Test
    @DisplayName("deu velha: nove casas preenchidas e nenhum vencedor")
    void velha() {
        jogar(0, 0, 0, 1, 0, 2, 1, 1, 1, 0, 1, 2, 2, 1, 2, 0, 2, 2);

        assertNull(tabuleiro.vencedor());
        assertTrue(tabuleiro.estaCheio());
    }
}
