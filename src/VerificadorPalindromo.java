import java.util.Stack;

public class VerificadorPalindromo {
    public static boolean ehPalindromo(String palavra) {
        // Remove espaços e padroniza para minúsculas
        palavra = palavra.toLowerCase().replaceAll("\\s+", "");
        Stack<Character> pilha = new Stack<>();

        // Passo 1: Coloca todos os caracteres na pilha
        for (int i = 0; i < palavra.length(); i++) {
            pilha.push(palavra.charAt(i));
        }

        // Passo 2: Compara a palavra original com o que sai da pilha (ordem inversa)
        for (int i = 0; i < palavra.length(); i++) {
            if (palavra.charAt(i) != pilha.pop()) {
                return false; // Se um caractere for diferente, não é palíndromo
            }
        }

        return true;
    }

    public static void main(String[] args) {
        System.out.println("=== Verificador de Palíndromos com Pilha (Stack Nativa) ===");
        
        String[] testes = {
            "OVO",
            "A sacada da casa",
            "Anotaram a data da maratona",
            "Radar",
            "Java",
            "Algoritmo"
        };

        for (String teste : testes) {
            System.out.println("A palavra/frase '" + teste + "' é palíndromo? " + ehPalindromo(teste));
        }
    }
}