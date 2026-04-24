public class Main {
    public static void main(String[] args) {
        System.out.println("=== Testando Lista Encadeada ===");
        ListaEncadeada lista = new ListaEncadeada();

        System.out.println("Tamanho inicial: " + lista.tamanho());

        System.out.println("\nInserindo elementos: 10, 20, 30");
        lista.inserir(10);
        lista.inserir(20);
        lista.inserir(30);
        lista.imprimir();

        System.out.println("Tamanho após inserções: " + lista.tamanho());

        System.out.println("\nRemovendo elemento (20):");
        lista.remover(20);
        lista.imprimir();

        System.out.println("Tamanho após remoção: " + lista.tamanho());
        
        System.out.println("\nTestando método contem:");
        System.out.println("A lista contém o valor 10? " + lista.contem(10));
        System.out.println("A lista contém o valor 30? " + lista.contem(30));
        System.out.println("A lista contém o valor 50? " + lista.contem(50));
    }
}