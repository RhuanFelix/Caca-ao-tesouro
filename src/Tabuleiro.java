import java.util.Random;

public class Tabuleiro {
    private final int TAM = 6;
    private ElementoTabuleiro[][] tabuleiro = new ElementoTabuleiro[TAM][TAM];

    public void preencherTabuleiro() {
        for (int i = 0; i < TAM; i++) {
            for (int j = 0; j < TAM; j++) {
                if (tabuleiro[i][j] == null) {
                    tabuleiro[i][j] = new Vazio();
                }
            }
        }
    }

    public void posicionar(ElementoTabuleiro elementoTabuleiro, int quantidade) {
        Random random = new Random();
        int colocados = 0;
        int tamanho = tabuleiro.length;
        while (colocados < quantidade) {
            int i = random.nextInt(tamanho);
            int j = random.nextInt(tamanho);
            if (tabuleiro[i][j] == null) {
                tabuleiro[i][j] = elementoTabuleiro;
                colocados++;
            }
        }
    }

    public int getTAM() {
        return TAM;
    }

    public ElementoTabuleiro[][] getTabuleiro() {
        return tabuleiro;
    }

    public void setTabuleiro(ElementoTabuleiro[][] tabuleiro) {
        this.tabuleiro = tabuleiro;
    }
}
