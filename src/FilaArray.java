public class FilaArray {
    private final int[] array;
    private int inicio, fim, tamanho;
    private final int capacidade;

    public FilaArray(int capacidade) {
        this.capacidade = capacidade;
        this.array = new int[capacidade];
        this.inicio = 0; 
        this.fim = -1; 
        this.tamanho = 0;
    }

    public void enqueue(int valor) {
        if (fim == capacidade - 1) throw new RuntimeException("Fila Cheia");
        array[++fim] = valor;
        tamanho++;
    }

    public int dequeue() {
        if (tamanho == 0) throw new RuntimeException("Fila Vazia");
        int valor = array[inicio++];
        tamanho--;
        return valor;
    }

    public int peek() {
        if (tamanho == 0) throw new RuntimeException("Fila Vazia");
        return array[inicio];
    }
}
