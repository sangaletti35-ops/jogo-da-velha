import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

/**
 * Partidas inteiras, do começo ao fim: o teclado é simulado com um texto
 * e o teste confere o que o jogo escreveu na tela.
 */
@DisplayName("Partida completa (Game)")
class GameTest {

    //nomes dos jogadores e, depois, uma jogada por linha: "linha coluna"
    private static final String VITORIA_DUPLA =
            "Ana\nBia\n0 1\n1 1\n0 2\n2 2\n1 0\n2 1\n2 0\n1 2\n0 0\n";
    private static final String VELHA =
            "Ana\nBia\n0 0\n0 1\n0 2\n1 1\n1 0\n1 2\n2 1\n2 0\n2 2\n";

    private static String jogar(String teclado) {
        ByteArrayOutputStream tela = new ByteArrayOutputStream();
        new Game(new Scanner(teclado + "não\n"), new PrintStream(tela, true, StandardCharsets.UTF_8)).executar();
        return tela.toString(StandardCharsets.UTF_8);
    }

    private static int vezesQueAparece(String texto, String trecho) {
        int vezes = 0;
        for (int i = texto.indexOf(trecho); i >= 0; i = texto.indexOf(trecho, i + 1)) {
            vezes++;
        }
        return vezes;
    }

    @Test
    @DisplayName("x vence e é anunciado pelo nome")
    void xVence() {
        String tela = jogar("Ana\nBia\n0 0\n1 0\n0 1\n1 1\n0 2\n");

        assertTrue(tela.contains("Ana (x) venceu a partida!"));
    }

    @Test
    @DisplayName("o vence e é anunciado pelo nome")
    void oVence() {
        String tela = jogar("Ana\nBia\n0 0\n1 0\n0 1\n1 1\n2 2\n1 2\n");

        assertTrue(tela.contains("Bia (o) venceu a partida!"));
    }

    @Test
    @DisplayName("deu velha: anuncia o empate com os dois nomes")
    void velha() {
        String tela = jogar(VELHA);

        assertTrue(tela.contains("Deu velha!"));
        assertTrue(tela.contains("Ana e Bia empataram!"));
        assertFalse(tela.contains("venceu"));
    }

    @Test
    @DisplayName("casa ocupada: avisa e pede outra jogada")
    void casaOcupada() {
        //Bia tenta jogar onde a Ana já jogou (0,0)
        String tela = jogar("Ana\nBia\n0 0\n0 0\n1 1\n0 1\n2 2\n0 2\n");

        assertEquals(1, vezesQueAparece(tela, "Essa casa já está ocupada. Tente novamente!"));
        assertTrue(tela.contains("Ana (x) venceu a partida!"));
    }

    @Test
    @DisplayName("letra ou número fora de 0 a 2: avisa e pede de novo, sem quebrar")
    void valorInvalido() {
        String tela = jogar("Ana\nBia\n9\na\n0\n0\n1 0\n0 1\n1 1\n0 2\n");

        assertEquals(2, vezesQueAparece(tela, "Valor inválido! Digite 0, 1 ou 2."));
        assertTrue(tela.contains("Ana (x) venceu a partida!"));
    }

    @Nested
    @DisplayName("regressões: bugs da versão anterior que não podem voltar")
    class Regressoes {

        @Test
        @DisplayName("fechar linha e coluna na mesma jogada anuncia o vencedor uma única vez")
        void vitoriaDupla() {
            String tela = jogar(VITORIA_DUPLA);

            assertEquals(1, vezesQueAparece(tela, "venceu"));
            assertTrue(tela.contains("Ana (x) venceu a partida!"));
            assertFalse(tela.contains("Deu velha!"));
        }

        @Test
        @DisplayName("o empate não junta os nomes (era \"AnaBiaempataram!\")")
        void nomesSeparadosNoEmpate() {
            assertFalse(jogar(VELHA).contains("AnaBia"));
        }

        @Test
        @DisplayName("não imprime 0 ou 1 de depuração a cada jogada")
        void semPrintDeDepuracao() {
            String tela = jogar(VELHA);

            assertTrue(tela.lines().map(String::strip).noneMatch(l -> l.equals("0") || l.equals("1")));
        }

        @Test
        @DisplayName("main é public, para o jogo rodar em qualquer Java a partir do 17")
        void mainPublico() throws NoSuchMethodException {
            //getMethod só encontra métodos public: sem o public, este teste falha
            Method main = Main.class.getMethod("main", String[].class);

            assertTrue(Modifier.isStatic(main.getModifiers()));
        }
    }
}
