package xadrez;

public class Cavalo extends Peca implements Movimento { // Ajustado para Movimentavel

    public Cavalo(String cor, String posicao) {
        super(cor, posicao);
    }

    @Override
    public void mover(String posicaoDestino) {
        System.out.println("> Cavalo " + getCor() + " movendo em L...");
        // Corrigido: getPosicao() e setPosicao()
        System.out.println("De: " + getPosicao() + " -> Pra: " + posicaoDestino);
        setPosicao(posicaoDestino);
        System.out.println("---");
    }
}