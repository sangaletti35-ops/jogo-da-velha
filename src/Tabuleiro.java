/**
 * As regras do jogo da velha: as nove casas, as jogadas aceitas, a vitória e o empate.
 *
 * Esta classe não lê o teclado nem escreve na tela. Por isso dá para testar
 * cada regra automaticamente (veja test/TabuleiroTest.java), sem precisar
 * jogar uma partida inteira a cada mudança no código.
 */
public class Tabuleiro {

    public static final String X = "x";
    public static final String O = "o";
    //célula vazia é um espaço, para o desenho do tabuleiro ficar alinhado
    public static final String VAZIO = " ";

    private final String[][] casas = new String[3][3];
    private int jogadas = 0;

    public Tabuleiro() {
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                casas[linha][coluna] = VAZIO;
            }
        }
    }

    /** O que está na casa: "x", "o" ou um espaço (vazia). */
    public String casa(int linha, int coluna) {
        return casas[linha][coluna];
    }

    /**
     * Marca a casa com o símbolo de quem está jogando.
     *
     * @return true se a jogada foi aceita; false se a casa já estava ocupada
     *         (nesse caso nada muda e o jogador deve escolher outra casa)
     * @throws IllegalArgumentException se a posição estiver fora do tabuleiro ou
     *         o símbolo não for "x" nem "o": isso é erro no programa, não do jogador
     */
    public boolean marcar(int linha, int coluna, String simbolo) {
        if (linha < 0 || linha > 2 || coluna < 0 || coluna > 2) {
            throw new IllegalArgumentException("Posição fora do tabuleiro: " + linha + "," + coluna);
        }
        if (!X.equals(simbolo) && !O.equals(simbolo)) {
            throw new IllegalArgumentException("Símbolo inválido: " + simbolo);
        }
        //compara com equals: em String, o == verifica se é o mesmo objeto, não se o texto é igual
        if (!casas[linha][coluna].equals(VAZIO)) {
            return false;
        }
        casas[linha][coluna] = simbolo;
        jogadas++;
        return true;
    }

    /** Símbolo de quem completou uma linha, coluna ou diagonal; null se ninguém venceu. */
    public String vencedor() {
        for (int i = 0; i < 3; i++) {
            if (tresIguais(casas[i][0], casas[i][1], casas[i][2])) {
                return casas[i][0]; //linha i
            }
            if (tresIguais(casas[0][i], casas[1][i], casas[2][i])) {
                return casas[0][i]; //coluna i
            }
        }
        if (tresIguais(casas[0][0], casas[1][1], casas[2][2])) {
            return casas[1][1]; //diagonal principal
        }
        if (tresIguais(casas[2][0], casas[1][1], casas[0][2])) {
            return casas[1][1]; //diagonal secundária
        }
        return null;
    }

    /** As nove casas foram preenchidas. Se ninguém venceu, deu velha. */
    public boolean estaCheio() {
        return jogadas == 9;
    }

    private static boolean tresIguais(String a, String b, String c) {
        return !a.equals(VAZIO) && a.equals(b) && a.equals(c);
    }

    //método para vasculhar casas e colunas e ver se elas estão vazias ao iniciar uma nova partida
    public void limpar() {
        for (int linha = 0; linha < 3; linha++) {
            for (int coluna = 0; coluna < 3; coluna++) {
                casas [linha][coluna] = VAZIO;
            }
        }
    }
}
