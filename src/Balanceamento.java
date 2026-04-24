import java.util.Stack;

public class Balanceamento {
    public static boolean estaBalanceado(String expressao) {
        Stack<Character> pilha = new Stack<>();

        for (char c : expressao.toCharArray()) {
            if (c == '(') {
                pilha.push(c); // Guarda a abertura
            } else if (c == ')') {
                if (pilha.isEmpty()) return false; // Fechou sem ter aberto
                pilha.pop(); // Encontrou o par, remove da pilha
            }
        }
        return pilha.isEmpty(); // Se sobrar algo, está desbalanceado 
    }

    public static void main(String[] args) {
        System.out.println("=== Verificador de Parênteses Balanceados ===");
        
        String[] testes = {
            "(())",
            "((()))",
            "(()",
            "())(",
            ")(",
            "((()()))()",
            "()()"
        };

        for (String teste : testes) {
            System.out.println("A expressão '" + teste + "' está balanceada? " + estaBalanceado(teste));
        }
    }
}
