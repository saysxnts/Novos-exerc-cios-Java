public class Fila {
    private static final int CAPACIDADE_MAXIMA = 5;
    private int[] dados;
    private int inicio;
    private int fim;
    private int tamanho;

    public Fila() {
        this.dados = new int[CAPACIDADE_MAXIMA];
        this.inicio = 0;
        this.fim = -1;
        this.tamanho = 0;
    }

    public void enfileirar(int valor) {
        if (this.tamanho < CAPACIDADE_MAXIMA) {
            this.fim = (this.fim + 1) % CAPACIDADE_MAXIMA;
            this.dados[this.fim] = valor;
            this.tamanho++;
            System.out.println("Valor " + valor + " enfileirado.");
        } else {
            System.out.println("Erro: A fila está cheia! Não é possível enfileirar.");
        }
    }

    public int desenfileirar() {
        if (this.tamanho > 0) {
            int valorDesenfileirado = this.dados[this.inicio];
            this.inicio = (this.inicio + 1) % CAPACIDADE_MAXIMA;
            this.tamanho--;
            System.out.println("Valor " + valorDesenfileirado + " desenfileirado.");
            return valorDesenfileirado;
        } else {
            System.out.println("Erro: A fila está vazia! Não é possível desenfileirar.");
            return -1;
        }
    }

    public void mostrar() {
        if (this.tamanho == 0) {
            System.out.println("Fila: [ VAZIA ]");
            return;
        }
        System.out.print("Fila (Início -> Fim): [ ");
        int indice = this.inicio;
        for (int i = 0; i < this.tamanho; i++) {
            System.out.print(this.dados[indice] + " ");
            indice = (indice + 1) % CAPACIDADE_MAXIMA;
        }
        System.out.println("]");
    }
}