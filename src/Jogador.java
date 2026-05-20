import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Jogador {
    private final Set<String> visitados = new HashSet<>();
    private int posicaoX = 0, posicaoY = 0;
    private int pontos = 0, movimentos = 0;

    public int getPontos(ElementoTabuleiro[][] tabuleiro, int TAM) {
        Scanner scanner = new Scanner(System.in);
        while (movimentos < 10) {
            System.out.println("\nVocê está na posição (" + posicaoX + "," + posicaoY + ")");
            String pos = posicaoX + "," + posicaoY;
            if (!visitados.contains(pos)) {
                int resultado = tabuleiro[posicaoX][posicaoY].interagir();
                pontos += resultado;
                visitados.add(pos);
                System.out.println("Você encontrou: " + tabuleiro[posicaoX][posicaoY].simbolo() + " (Pontos: " + resultado + ")");
            } else {
                System.out.println("⚠️ Você já esteve aqui.");
            }
            System.out.println("Pontos atuais: " + pontos);
            moverPosicao(scanner, TAM);
            movimentos++;
        }
        scanner.close();
        return pontos;
    }

    private void moverPosicao(Scanner scanner, int TAM) {
        System.out.print("Mover (W/A/S/D): ");
        String move = scanner.nextLine().toUpperCase();
        switch (move) {
            case "W": if (posicaoX > 0) posicaoX--; break;
            case "S": if (posicaoX < TAM - 1) posicaoX++; break;
            case "A": if (posicaoY > 0) posicaoY--; break;
            case "D": if (posicaoY < TAM - 1) posicaoY++; break;
            default: System.out.println("Movimento inválido.");
        }
    }
}
