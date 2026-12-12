public class Main {
    //o "public" é obrigatório até o Java 24: sem ele, o Java 17 e o 21
    //recusam rodar o programa ("Main method not found")
    public static void main(String[] args) {
        //criando objeto do tipo game
        Game jogo = new Game();

        //chamando método executar da classe game
        jogo.executar();
    }
}
