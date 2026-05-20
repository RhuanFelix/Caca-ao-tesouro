public class CacaTesouroJogo {
    public void iniciarJogo() {
        Tabuleiro tabuleiro = new Tabuleiro();
        Jogador jogador = new Jogador();

        tabuleiro.posicionar(new Tesouro(), 3);
        tabuleiro.posicionar(new Armadilha(), 3);
        tabuleiro.preencherTabuleiro();

        System.out.println("🎯 Bem-vindo ao Caça ao Tesouro!");
        int pontos = jogador.getPontos(tabuleiro.getTabuleiro(), tabuleiro.getTAM());
        System.out.println("🎮 Fim de jogo! Você fez " + pontos + " pontos.");
    }
}
