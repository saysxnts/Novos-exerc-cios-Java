import java.util.Scanner;

public class Principal {

    private static Scanner scanner = new Scanner(System.in);

    private static Lista lista = new Lista();
    private static Pilha pilha = new Pilha();
    private static Fila fila = new Fila();

    public static void main(String[] args) {
        int opcao;
        do {
            mostrarMenuPrincipal();
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    menuLista();
                    break;
                case 2:
                    menuPilha();
                    break;
                case 3:
                    menuFila();
                    break;
                case 0:
                    System.out.println("Encerrando o programa...");
                    break;
                default:
                    System.out.println("Opção inválida. Tente novamente.");
            }
        } while (opcao != 0);

        scanner.close();
    }

    private static void mostrarMenuPrincipal() {
        System.out.println("\n--- MENU DE ESTRUTURA DE DADOS ---");
        System.out.println("1. Testar Lista (Tamanho 5)");
        System.out.println("2. Testar Pilha (Tamanho 5)");
        System.out.println("3. Testar Fila (Tamanho 5)");
        System.out.println("0. Sair");
        System.out.print("Escolha uma opção: ");
    }

    private static void menuLista() {
        int opcao;
        do {
            System.out.println("\n--- MENU LISTA ---");
            System.out.println("1. Inserir valor");
            System.out.println("2. Mostrar lista");
            System.out.println("9. Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor a inserir: ");
                    int valor = lerOpcao();
                    lista.inserir(valor);
                    break;
                case 2:
                    lista.mostrar();
                    break;
                case 9:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 9);
    }

    private static void menuPilha() {
        int opcao;
        do {
            System.out.println("\n--- MENU PILHA ---");
            System.out.println("1. Empilhar (Push)");
            System.out.println("2. Desempilhar (Pop)");
            System.out.println("3. Mostrar pilha");
            System.out.println("9. Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor a empilhar: ");
                    int valor = lerOpcao();
                    pilha.empilhar(valor);
                    break;
                case 2:
                    pilha.desempilhar();
                    break;
                case 3:
                    pilha.mostrar();
                    break;
                case 9:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 9);
    }

    private static void menuFila() {
        int opcao;
        do {
            System.out.println("\n--- MENU FILA ---");
            System.out.println("1. Enfileirar (Enqueue)");
            System.out.println("2. Desenfileirar (Dequeue)");
            System.out.println("3. Mostrar fila");
            System.out.println("9. Voltar ao menu principal");
            System.out.print("Escolha uma opção: ");
            opcao = lerOpcao();
            switch (opcao) {
                case 1:
                    System.out.print("Digite o valor a enfileirar: ");
                    int valor = lerOpcao();
                    fila.enfileirar(valor);
                    break;
                case 2:
                    fila.desenfileirar();
                    break;
                case 3:
                    fila.mostrar();
                    break;
                case 9:
                    System.out.println("Voltando...");
                    break;
                default:
                    System.out.println("Opção inválida.");
            }
        } while (opcao != 9);
    }

    private static int lerOpcao() {
        while (!scanner.hasNextInt()) {
            System.out.println("Entrada inválida. Por favor, digite um número.");
            scanner.next();
        }
        return scanner.nextInt();
    }
}