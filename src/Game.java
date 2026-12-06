import java.util.Scanner;

public class Game {

    Scanner j = new Scanner(System.in);

    //criando arey para as linhas do tabuleiro
    String[][] tabuleiro = new String[3][3];

    //para saber se será x ou 0
    //se igual a 0 será 0; se 1 = x
    private int jogador = 0;

    //método para criar vazio nas colunas;
    public Game(){
        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                tabuleiro[i][j] = " ";
            }
        }
    }
    public void executar() {
       //no método executar, chamando o método tela
        tela();
        //no comando executar chama a verificação de jogador
        verificarjogador();
        System.out.println(jogador);
    }

    //método para a criação da tela a partir da matriz
    public void tela(){
        System.out.println("   0   1   2");
        System.out.println(" 0 " + tabuleiro [0][0] + " | " + tabuleiro [0][1] + " | " + tabuleiro [0][2]);
        System.out.println(" 1 " + tabuleiro [1][0] + " | " + tabuleiro [1][1] + " | " + tabuleiro [1][2]);
        System.out.println(" 2 " + tabuleiro [2][0] + " | " + tabuleiro [2][1] + " | " + tabuleiro [2][2]);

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

        System.out.println("Digite a linha escolhida: ");
        linha_jogada = j.nextInt();

        System.out.println("Digite a coluna escolhida: ");
        coluna_jogada = j.nextInt();

        if (linha_jogada >= 0 && linha_jogada < 3 &&
                coluna_jogada >= 0 && coluna_jogada < 3 &&
                tabuleiro[linha_jogada][coluna_jogada].equals(" ")) {

            // marcar a jogada aqui

        }
    }
}
