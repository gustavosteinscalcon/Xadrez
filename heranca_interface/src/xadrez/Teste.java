package xadrez;

public class Teste {
    public static void main(String[] args) {

        Cavalo c = new Cavalo("branco", "b1");
        Bispo b = new Bispo("preto", "c8");

        System.out.println("--- Iniciando teste de mov ---");

        c.mover("c3");
        b.mover("f5");

        System.out.println("Movimentação finalizada.");
    }
}