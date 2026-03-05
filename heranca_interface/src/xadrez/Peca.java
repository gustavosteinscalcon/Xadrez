package xadrez;

public abstract class Peca {
    protected String cor;
    protected String posicao;

    public Peca(String cor, String posicao) {
        this.cor = cor;
        this.posicao = posicao;
    }

    public String getCor() {
        return cor;
    }

    public String getPosicao() {
        return posicao;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }
}