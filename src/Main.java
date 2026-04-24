public class Main {
    public static void main(String[] args) {
        ListaDuplamenteEncadeada listaDupla = new ListaDuplamenteEncadeada();

        System.out.println("Testando lista duplamente encadeada vazia:");
        listaDupla.imprimirDireto();
        listaDupla.imprimirReverso();

        System.out.println("\nInserindo elementos no final (10, 20, 30):");
        listaDupla.inserirNoFinal(10);
        listaDupla.inserirNoFinal(20);
        listaDupla.inserirNoFinal(30);
        listaDupla.imprimirDireto();
        listaDupla.imprimirReverso();

        System.out.println("\nInserindo elementos no início (5, 0):");
        listaDupla.inserirNoInicio(5);
        listaDupla.inserirNoInicio(0);
        listaDupla.imprimirDireto();
        listaDupla.imprimirReverso();
    }
}
