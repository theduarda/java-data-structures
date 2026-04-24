public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testando Fila Array ===");
        FilaArray fila = new FilaArray(3);

        System.out.println("\nTentando desenfileirar de uma fila vazia:");
        try {
            fila.dequeue();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nEnfileirando elementos: 10, 20, 30");
        fila.enqueue(10);
        fila.enqueue(20);
        fila.enqueue(30);

        System.out.println("Primeiro da fila (peek): " + fila.peek());

        System.out.println("\nTentando enfileirar em uma fila cheia (40):");
        try {
            fila.enqueue(40);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }

        System.out.println("\nDesenfileirando elementos:");
        System.out.println("Removido: " + fila.dequeue());
        System.out.println("Novo primeiro (peek): " + fila.peek());
        System.out.println("Removido: " + fila.dequeue());
        System.out.println("Removido: " + fila.dequeue());
        
        System.out.println("\nTentando consultar primeiro de uma fila vazia:");
        try {
            fila.peek();
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}