import java.util.Stack;

public class Main {

    // Método que você forneceu para verificar palíndromo usando sua PilhaChar
    public static boolean isPalindromo(String palavra) {
        String limpa = palavra.replaceAll("\\s+", "").toLowerCase();
        PilhaChar pilha = new PilhaChar(limpa.length()); // Assumindo uma pilha de caracteres
        
        for (char c : limpa.toCharArray()) pilha.push(c);
        
        StringBuilder invertida = new StringBuilder();
        while (!pilha.isEmpty()) invertida.append(pilha.pop());
        
        return limpa.equals(invertida.toString());
    }

    // Método que você forneceu usando a classe Stack nativa do Java
    public static void inverter(String palavra) {
        Stack<Character> pilha = new Stack<>();
        for (char c : palavra.toCharArray()) {
            pilha.push(c);
        }
        
        System.out.print("Entrada: " + palavra + " -> Saída: ");
        while (!pilha.isEmpty()) {
            System.out.print(pilha.pop());
        }
        System.out.println(); // Quebra de linha no final
    }

    public static void main(String[] args) {
        System.out.println("=== Inversão de Palavra com java.util.Stack ===");
        
        // Usando o método que você enviou
        inverter("ALGORITMO");
        inverter("ESTRUTURAS");

        System.out.println("\n=== Testando o seu método isPalindromo ===");
        System.out.println("OVO -> " + isPalindromo("OVO"));
        System.out.println("A sacada da casa -> " + isPalindromo("A sacada da casa"));
    }
}
