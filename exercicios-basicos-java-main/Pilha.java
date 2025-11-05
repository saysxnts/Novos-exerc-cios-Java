public class Pilha {
    private static final int CAPACIDADE_MAXIMA = 5;
    private int[] dados;
    private int topo;

    public Pilha() {
        this.dados = new int[CAPACIDADE_MAXIMA];
        this.topo = -1;
    }

    public void empilhar(int valor) {
        if (this.topo < CAPACIDADE_MAXIMA - 1) {
            this.topo++;
            this.dados[this.topo] = valor;
            System.out.println("Valor " + valor + " empilhado.");
        } else {
            System.out.println("Erro: A pilha está cheia! Não é possível empilhar.");
        }
    }

    public int desempilhar() {
        if (this.topo >= 0) {
            int valorDesempilhado = this.dados[this.topo];
            this.topo--;
            System.out.println("Valor " + valorDesempilhado + " desempilhado.");
            return valorDesempilhado;
        } else {
            System.out.println("Erro: A pilha está vazia! Não é possível desempilhar.");
            return -1;
        }
    }

    public void mostrar() {
        if (this.topo == -1) {
            System.out.println("Pilha: [ VAZIA ]");
            return;
        }
        System.out.print("Pilha (Base -> Topo): [ ");
        for (int i = 0; i <= this.topo; i++) {
            System.out.print(this.dados[i] + " ");
        }
        System.out.println("]");
    }
}