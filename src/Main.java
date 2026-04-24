public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testando Pilha Array ===");
        PilhaArray pilha = new PilhaArray(3);

        System.out.println("\nTentando desempilhar de uma pilha vazia:");
        try {
            pilha.pop();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nEmpilhando elementos: 10, 20, 30");
        pilha.push(10);
        pilha.push(20);
        pilha.push(30);

        System.out.println("Elemento no topo (peek): " + pilha.peek());

        System.out.println("\nTentando empilhar em uma pilha cheia (40):");
        try {
            pilha.push(40);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nDesempilhando elementos:");
        System.out.println("Removido: " + pilha.pop());
        System.out.println("Novo topo (peek): " + pilha.peek());
        System.out.println("Removido: " + pilha.pop());
        System.out.println("Removido: " + pilha.pop());

        System.out.println("\nTentando consultar o topo de uma pilha vazia:");
        try {
            pilha.peek();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
