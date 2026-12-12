import java.io.PrintStream;
import java.util.Scanner;

/**
 * A partida: pede os nomes, desenha o tabuleiro, lê as jogadas e anuncia o resultado.
 * As regras em si (jogada válida, vitória, empate) ficam na classe Tabuleiro.
 */
public class Game {

    private final Scanner entrada;
    private final PrintStream saida;

    //separação de tabuleiro e game. Quando quisermos adicionar qualquer mudança nas regras não precisamos revisitar toda a classe game para isso,
    //basta fazer na classe tabuleiro
    private final Tabuleiro tabuleiro = new Tabuleiro();

    //de quem é a vez: 1 = x (primeiro jogador), 0 = o (segundo jogador)
    private int jogador = 0;
    //vira 0 quando a partida termina
    private int parada = 1;

    //variaveis para guardar nome dos jogadores
    private String nome1;
    private String nome2;

    //jogo de verdade: lê do teclado e escreve no console
    public Game() {
        this(new Scanner(System.in), System.out);
    }

    //usado pelos testes, que simulam o teclado e conferem o que apareceu na tela
    public Game(Scanner entrada, PrintStream saida) {
        this.entrada = entrada;
        this.saida = saida;
    }

    public void executar() {
        pegandoNomes();

        //laço da partida: desenha, troca a vez, pede a jogada e verifica o resultado
        do {
            tela();
            verificarjogador();
            jogadas();
            verificarPartida();
        } while (parada != 0);
    }


    private void pegandoNomes() {
        saida.println("Digite o nome do primeiro jogador: ");
        nome1 = entrada.nextLine();

        saida.println("Digite o nome do segundo jogador: ");
        nome2 = entrada.nextLine();
    }

    //desenha o tabuleiro lendo as casas na hora: nada fica guardado como texto pronto
    private void tela() {
        String topo      = "   ┌─────┬─────┬─────┐";
        String separador = "   ├─────┼─────┼─────┤";
        String base      = "   └─────┴─────┴─────┘";

        saida.println("      0     1     2");
        saida.println(topo);
        for (int linha = 0; linha < 3; linha++) {
            saida.println(" " + linha + " │  " + tabuleiro.casa(linha, 0) + "  │  "
                    + tabuleiro.casa(linha, 1) + "  │  " + tabuleiro.casa(linha, 2) + "  │");
            saida.println(linha < 2 ? separador : base);
        }
        saida.println();
    }

    //se o jogador 0 (o) jogou, agora é a vez do 1 (x), e vice-versa
    private void verificarjogador() {
        if (jogador == 0) {
            jogador = 1;
        } else {
            jogador = 0;
        }
    }

    //enquanto o jogador não fizer uma jogada válida, repete
    private void jogadas() {
        while (true) {
            saida.println(nomeDaVez() + " jogando (" + simboloDaVez() + ")");

            int linha = lerPosicao("Digite a linha escolhida (0, 1 ou 2): ");
            int coluna = lerPosicao("Digite a coluna escolhida (0, 1 ou 2): ");

            //o tabuleiro só aceita a jogada se a casa estiver livre
            if (tabuleiro.marcar(linha, coluna, simboloDaVez())) {
                return;
            }
            saida.println("Essa casa já está ocupada. Tente novamente!");
        }
    }

    //só aceita 0, 1 ou 2: letras e números fora do tabuleiro são recusados sem quebrar o programa
    private int lerPosicao(String pergunta) {
        saida.println(pergunta);
        String texto = entrada.next();
        while (!texto.equals("0") && !texto.equals("1") && !texto.equals("2")) {
            saida.println("Valor inválido! Digite 0, 1 ou 2.");
            texto = entrada.next();
        }
        return Integer.parseInt(texto);
    }


    private void verificarPartida() {
        //só quem acabou de jogar pode ter completado uma linha, coluna ou diagonal
        if (tabuleiro.vencedor() != null) {
            tela();
            saida.println(nomeDaVez() + " (" + simboloDaVez() + ") venceu a partida!");
            parada = 0;
            saida.println("Deseja jogar novamente? (sim/não)");
            String novaPartida = entrada.next();

            if (novaPartida.equalsIgnoreCase("sim")) {
                System.out.println("Iniciando nova partida!");
                tabuleiro.limpar();
                jogador = 0;
                parada = 1;

            } else {
                System.out.println("Partida encerrada!");
            }
        } else if (tabuleiro.estaCheio()) {
            //ninguém venceu e as nove casas foram preenchidas
            tela();
            saida.println("Deu velha!");
            saida.println(nome1 + " e " + nome2 + " empataram!");
            parada = 0;
            saida.println("Deseja jogar novamente? (sim/não)");
            String novaPartida = entrada.next();
            if (novaPartida.equalsIgnoreCase("sim")) {
                System.out.println("Iniciando nova partida!");
                tabuleiro.limpar();
                jogador = 0;
                parada = 1;
            } else {
                System.out.println("Partida encerrada!");
            }
        }
    }

    private String nomeDaVez() {
        return jogador == 1 ? nome1 : nome2;
    }

    private String simboloDaVez() {
        return jogador == 1 ? Tabuleiro.X : Tabuleiro.O;
    }
}
