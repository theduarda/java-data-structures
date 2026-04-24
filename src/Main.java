public class Main {

    // Método que você forneceu
    public static boolean isPalindromo(String palavra) {
        String limpa = palavra.replaceAll("\\s+", "").toLowerCase();
        PilhaChar pilha = new PilhaChar(limpa.length()); // Assumindo uma pilha de caracteres
        
        for (char c : limpa.toCharArray()) pilha.push(c);
        
        StringBuilder invertida = new StringBuilder();
        while (!pilha.isEmpty()) invertida.append(pilha.pop());
        
        return limpa.equals(invertida.toString());
    }

    public static void main(String[] args) {
        System.out.println("=== Inversão de Palavra com Pilha ===");
        
        // O programa que lê a palavra e imprime de trás para frente
        String palavra = "ALGORITMO";
        PilhaChar pilha = new PilhaChar(palavra.length());
        
        for (char c : palavra.toCharArray()) {
            pilha.push(c);
        }
        
        StringBuilder palavraInvertida = new StringBuilder();
        while (!pilha.isEmpty()) {
            palavraInvertida.append(pilha.pop());
        }
        
        System.out.println("Entrada: " + palavra + " -> Saída: " + palavraInvertida.toString());

        System.out.println("\n=== Testando o seu método isPalindromo ===");
        System.out.println("OVO -> " + isPalindromo("OVO"));
        System.out.println("A sacada da casa -> " + isPalindromo("A sacada da casa"));
        System.out.println("JAVA -> " + isPalindromo("JAVA"));
    }
}
