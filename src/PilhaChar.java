public class PilhaChar {
    private final char[] array;
    private int topo;
    private final int capacidade;

    public PilhaChar(int capacidade) {
        this.capacidade = capacidade;
        this.array = new char[capacidade];
        this.topo = -1; // Pilha vazia
    }

    public void push(char valor) {
        if (topo == capacidade - 1) throw new RuntimeException("Stack Overflow: Pilha Cheia");
        array[++topo] = valor;
    }

    public char pop() {
        if (topo == -1) throw new RuntimeException("Stack Underflow: Pilha Vazia");
        return array[topo--];
    }

    public boolean isEmpty() {
        return topo == -1;
    }
}
