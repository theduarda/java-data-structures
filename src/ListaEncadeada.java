public class ListaEncadeada {
    private No cabeca;

    public ListaEncadeada() {
        this.cabeca = null;
    }

    // Inserção de elementos no final
    public void inserir(int valor) {
        No novoNo = new No(valor);
        
        // Caso especial: lista vazia
        if (this.cabeca == null) {
            this.cabeca = novoNo;
            return;
        }
        
        No atual = this.cabeca;
        while (atual.proximo != null) {
            atual = atual.proximo;
        }
        atual.proximo = novoNo;
    }

    // Remoção de um valor informado pelo usuário
    public boolean remover(int valor) {
        // Caso especial: lista vazia
        if (this.cabeca == null) {
            System.out.println("A lista está vazia. Não é possível remover o valor " + valor + ".");
            return false;
        }

        // Caso especial: remoção do primeiro elemento
        if (this.cabeca.valor == valor) {
            this.cabeca = this.cabeca.proximo;
            System.out.println("Valor " + valor + " removido com sucesso (era o primeiro elemento).");
            return true;
        }

        No atual = this.cabeca;
        while (atual.proximo != null && atual.proximo.valor != valor) {
            atual = atual.proximo;
        }

        // Valor não encontrado
        if (atual.proximo == null) {
            System.out.println("Valor " + valor + " não encontrado na lista.");
            return false;
        }

        // Remoção do elemento no meio ou final da lista
        atual.proximo = atual.proximo.proximo;
        System.out.println("Valor " + valor + " removido com sucesso.");
        return true;
    }

    // Impressão de todos os elementos da lista
    public void imprimir() {
        if (this.cabeca == null) {
            System.out.println("Lista vazia.");
            return;
        }

        No atual = this.cabeca;
        System.out.print("Lista: ");
        while (atual != null) {
            System.out.print(atual.valor + " -> ");
            atual = atual.proximo;
        }
        System.out.println("null");
    }

    // Verifica se um determinado valor está presente na lista
    public boolean contem(int valor) {
        No atual = this.cabeca;
        while (atual != null) {
            if (atual.valor == valor) {
                return true; // Valor encontrado
            }
            atual = atual.proximo;
        }
        return false; // Valor não encontrado
    }

    // Percorre todos os nós e retorna a quantidade total de elementos armazenados
    public int tamanho() {
        int contador = 0;
        No atual = this.cabeca;
        
        while (atual != null) {
            contador++;
            atual = atual.proximo;
        }
        
        return contador;
    }
}
