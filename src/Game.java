public class Game<string> {

    //criando arey para as linhas do tabuleiro
    String[][] tabuleiro = new String[3][3];

    //para saber se será x ou circulo
    private int jogador = 0;

    //método para criar vazio nas colunas;
    public Game(){
        for (int i=0; i<3; i++) {
            for (int j=0; j<3; j++) {
                tabuleiro[i][j] = "x";
            }
        }
    }
    public void executar() {
       //no método executar, chamando a tela
        tela();
    }

    //método para a criação da tela a partir da matriz
    public void tela(){
        System.out.println("   0   1   2");
        System.out.println(" 0 " + tabuleiro [0][0] + " | " + tabuleiro [0][1] + " | " + tabuleiro [0][2]);
        System.out.println(" 1 " + tabuleiro [1][0] + " | " + tabuleiro [1][1] + " | " + tabuleiro [1][2]);
        System.out.println(" 2 " + tabuleiro [2][0] + " | " + tabuleiro [2][1] + " | " + tabuleiro [2][2]);

    }
}
