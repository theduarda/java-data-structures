public class ListaDuplamenteEncadeada {
    private NoDuplo cabeca;
    private NoDuplo cauda;

    public ListaDuplamenteEncadeada() {
        this.cabeca = null;
        this.cauda = null;
    }

    // Inserção de elementos no início
    public void inserirNoInicio(int valor) {
        NoDuplo novoNo = new NoDuplo(valor);
        
        if (this.cabeca == null) {
            this.cabeca = novoNo;
            this.cauda = novoNo;
        } else {
            novoNo.proximo = this.cabeca;
            this.cabeca.anterior = novoNo;
            this.cabeca = novoNo;
        }
    }

    // Inserção de elementos no final
    public void inserirNoFinal(int valor) {
        NoDuplo novoNo = new NoDuplo(valor);
        
        if (this.cabeca == null) {
            this.cabeca = novoNo;
            this.cauda = novoNo;
        } else {
            this.cauda.proximo = novoNo;
            novoNo.anterior = this.cauda;
            this.cauda = novoNo;
        }
    }

    // Imprimir os elementos no sentido direto
    public void imprimirDireto() {
        if (this.cabeca == null) {
            System.out.println("Lista vazia.");
            return;
        }
        
        NoDuplo atual = this.cabeca;
        System.out.print("Sentido Direto: null <- ");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.proximo != null) {
                System.out.print(" <-> ");
            }
            atual = atual.proximo;
        }
        System.out.println(" -> null");
    }

    // Imprimir os elementos no sentido reverso
    public void imprimirReverso() {
        if (this.cauda == null) {
            System.out.println("Lista vazia.");
            return;
        }
        
        NoDuplo atual = this.cauda;
        System.out.print("Sentido Reverso: null <- ");
        while (atual != null) {
            System.out.print(atual.valor);
            if (atual.anterior != null) {
                System.out.print(" <-> ");
            }
            atual = atual.anterior;
        }
        System.out.println(" -> null");
    }
}
