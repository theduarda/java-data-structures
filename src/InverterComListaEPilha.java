import java.util.Stack;
import java.util.Scanner;

public class InverterComListaEPilha {
    public static void processar(ListaEncadeada lista) {
        Stack<Integer> pilha = new Stack<>();
        
        // Acessa o nó 'cabeca' da ListaEncadeada
        No aux = lista.cabeca;

        // Passo 1: Percorre a lista e transfere para a pilha 
        while (aux != null) {
            pilha.push(aux.valor);
            aux = aux.proximo;
        }

        // Passo 2: Exibe os valores desempilhando (ordem inversa) 
        System.out.println("Valores em ordem invertida:");
        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop() + " ");
        }
        System.out.println(); // Quebra de linha no final
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ListaEncadeada lista = new ListaEncadeada();

        System.out.println("=== Inversor de Sequência (Lista -> Pilha) ===");
        System.out.println("Digite uma sequência de números inteiros positivos.");
        System.out.println("Digite um número negativo ou zero para finalizar a inserção.");

        while (true) {
            System.out.print("Digite um número: ");
            int numero = scanner.nextInt();
            
            // Condição de parada (número <= 0)
            if (numero <= 0) {
                break;
            }
            
            lista.inserir(numero);
        }

        System.out.println("\nResumo da inserção (Lista):");
        lista.imprimir();

        System.out.println("\nProcessando inversão...");
        processar(lista);
        
        scanner.close();
    }
}
