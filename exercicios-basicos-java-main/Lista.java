public class Lista {
    private int[] dados;
    private int tamanho;
    private static final int CAPACIDADE_MAXIMA = 5;

    public Lista() {
        this.dados = new int[CAPACIDADE_MAXIMA];
        this.tamanho = 0;
    }

    public void inserir(int valor) {
        if (this.tamanho < CAPACIDADE_MAXIMA) {
            this.dados[this.tamanho] = valor;
            this.tamanho++;
            System.out.println("Valor " + valor + " inserido na lista.");
        } else {
            System.out.println("Erro: A lista está cheia! Não é possível inserir.");
        }
    }

    public void mostrar() {
        if (this.tamanho == 0) {
            System.out.println("Lista: [ VAZIA ]");
            return;
        }
        System.out.print("Lista: [ ");
        for (int i = 0; i < this.tamanho; i++) {
            System.out.print(this.dados[i] + " ");
        }
        System.out.println("]");
    }
}