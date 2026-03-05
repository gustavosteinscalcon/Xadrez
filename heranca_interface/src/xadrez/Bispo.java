package xadrez;

public class Bispo extends Peca implements Movimento{

    public Bispo(String cor, String posicao) {
        super(cor, posicao);
    }

    @Override
    public void mover(String posicaoDestino) {
        System.out.println("> Bispo " + getCor() + " na diagonal...");
        // Corrigido: getPosicao() e setPosicao()
        System.out.println("Saindo de " + getPosicao() + " e indo pra " + posicaoDestino);
        setPosicao(posicaoDestino);
        System.out.println("---");
    }
}