public class PilhaArray {
    private final int[] array;
    private int topo;
    private final int capacidade;

    public PilhaArray(int capacidade) {
        this.capacidade = capacidade;
        this.array = new int[capacidade];
        this.topo = -1; // Pilha vazia
    }

    public void push(int valor) {
        if (topo == capacidade - 1) throw new RuntimeException("Stack Overflow: Pilha Cheia");
        array[++topo] = valor; // Incrementa e insere
    }

    public int pop() {
        if (topo == -1) throw new RuntimeException("Stack Underflow: Pilha Vazia");
        return array[topo--]; // Retorna e decrementa
    }

    public int peek() {
        if (topo == -1) throw new RuntimeException("Pilha Vazia");
        return array[topo];
    }
}
