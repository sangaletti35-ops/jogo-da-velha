import java.util.Scanner;

public class Game {

    Scanner j = new Scanner(System.in);

    //criando arey para as linhas do tabuleiro
    String[][] tabuleiro = new String[3][3];

    //para saber se será x ou 0
    //se igual a 0 será 0; se 1 = x
    private int jogador = 0;
    private int parada = 1;
    private int contagem = 0;

    //variaveis para guardar nome dos jogadores
    private String nome1;
    private String nome2;

    public void pegandoNomes (){

        //pegando nome de jogadore
        System.out.println("Digite o nome do primeiro jogador: ");
        nome1 = j.nextLine();

        System.out.println("Digite o nome do segundo jogadore: ");
        nome2 = j.nextLine();
    }




    //método para criar vazio nas colunas;
    public Game(){
        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                tabuleiro[i][j] = " ";
            }
        }
    }
    public void executar() {

        //chamando método jogadores
            pegandoNomes();

        //laço de repetição
        do {

            //no método executar, chamando o método tela
            tela();
            //no comando executar chama a verificação de jogador
            verificarjogador();
            System.out.println(jogador);
            //chamando método jogadas para validação
            jogadas();
            verificarPartida();

        } while (parada != 0);
    }

    //método para a criação da tela a partir da matriz
    public void tela(){
        String topo      = "   ┌─────┬─────┬─────┐";
        String separador = "   ├─────┼─────┼─────┤";
        String base      = "   └─────┴─────┴─────┘";

        System.out.println("      0     1     2");
        System.out.println(topo);
        System.out.println(" 0 │  " + tabuleiro[0][0] + "  │  " + tabuleiro[0][1] + "  │  " + tabuleiro[0][2] + "  │");
        System.out.println(separador);
        System.out.println(" 1 │  " + tabuleiro[1][0] + "  │  " + tabuleiro[1][1] + "  │  " + tabuleiro[1][2] + "  │");
        System.out.println(separador);
        System.out.println(" 2 │  " + tabuleiro[2][0] + "  │  " + tabuleiro[2][1] + "  │  " + tabuleiro[2][2] + "  │");
        System.out.println(base);
        System.out.println();
    }

    //criando método para verificar jogador
    //se o jogador zero já jogou, agora é o 1
    //se o jogador 1 jogou, será a vez do zero
    public int verificarjogador() {
        if(jogador==0){
            jogador=1;
        } else {
            jogador=0;
        }
        return jogador;
    }


    //criando um método para jogadas
    public void jogadas(){
        int linha_jogada;
        int coluna_jogada;

        //adicionando laço de repetição
        //enquanto o jogador não fazer uma jogada válida, repete
        do {

            //para perdurar o nome dos jogadores
            if (jogador == 1) {
                System.out.println( nome1 + " jogando" + " (x)");
            } else {
                System.out.println(nome2 + " jogando" + " (o)");
            }

            System.out.println("Digite a linha escolhida (0, 1 ou 2): ");
            String texto = j.next();

            //acrescentando válidação: o jogo só segue se digitar 0,1,3 (colunas)
            //se digitar errado, avisa que a opção é inválida
            while (!texto.equals("0") && !texto.equals("1") && !texto.equals("2")) {
                System.out.println("Valor inválido! Digite 0, 1 ou 2.");
                texto = j.next();
            }

            linha_jogada = Integer.parseInt(texto);

            System.out.println("Digite a coluna escolhida (0, 1 ou 2): ");
            texto = j.next();

            //acrescentando válidação: o jogo só segue se digitar 0,1,3 (colunas)
            //se digitar errado, avisa que a opção é inválida
            while (!texto.equals("0") && !texto.equals("1") && !texto.equals("2")) {
                System.out.println("Valor inválido! Digite 0, 1 ou 2.");
                texto = j.next();
            }

            coluna_jogada = Integer.parseInt(texto);


            if (linha_jogada >= 0 && linha_jogada < 3 &&
                    coluna_jogada >= 0 && coluna_jogada < 3 &&
                    tabuleiro[linha_jogada][coluna_jogada].equals(" ")) {

                //se a jogada é válida, chamamos a função preencherTabela
                preencherTabela(linha_jogada, coluna_jogada);

                //conta a jogada válida, para saber quando o tabuleiro encheu
                contagem++;
                break;
            } else {
                System.out.println("Tente novamente!");
            }

        } while (true);

    }
    //função preencher tabela para povoar com x e o as colunas e linhas
    //para isso usamos if/else
    public String preencherTabela (int linha, int coluna) {
        if(jogador == 0) {
            tabuleiro [linha] [coluna] = "o";
        } else {
            tabuleiro[linha] [coluna] = "x";
        }
        return tabuleiro [linha][coluna];
    }

    public void verificarPartida() {

        //fazer contagem das linhas
        for (int i = 0; i <3; i++) {
            if (tabuleiro [i][0].equals(tabuleiro[i][1]) &&
                    tabuleiro[i][0].equals(tabuleiro[i][2]) &&
                    !tabuleiro[i][0].equals(" ")){
                if(jogador == 0) {
                    tela();
                    System.out.println(nome2 + " venceu jogando com o 0!");
                } else {
                    tela();
                    System.out.println(nome1 + " venceu jogando com o x!");
                }
                parada = 0;
                break;
            }
        }
        //verificar colunas
        for (int i = 0; i <3; i++) {
            if (tabuleiro [0][i].equals(tabuleiro[1][i]) &&
                    tabuleiro[0][i].equals(tabuleiro[2][i]) &&
                    !tabuleiro[0][i].equals(" ")){
                if(jogador == 0) {
                    tela();
                    System.out.println(nome2 + " venceu jogando com o 0!");
                } else {
                    tela();
                    System.out.println(nome1 + "venceu jogando com o x!");
                }
                parada = 0;
                break;
            }
        }
        //verificar diagonais
        if((tabuleiro[0][0].equals(tabuleiro[1][1]) &&
                tabuleiro [0][0].equals(tabuleiro[2][2]) &&
                !tabuleiro[0][0].equals(" ")) ||  (tabuleiro [2][0].equals(tabuleiro [1][1])
                && tabuleiro [2][0].equals(tabuleiro [0][2]) && !tabuleiro [2][0].equals(" "))) {
            if(jogador == 0) {
                tela();
                System.out.println(nome2 + "venceu com o 0!");
            } else {
                tela();
                System.out.println(nome1 + "venceu com o X!");
            }
            parada = 0;
        }

        //se ninguém venceu e o tabuleiro encheu, deu velha
        if (parada != 0 && contagem == 9) {
            tela();
            System.out.println("Deu velha!");
            System.out.println(nome1 + nome2 + "empataram!");
            parada = 0;
        }
    }

}