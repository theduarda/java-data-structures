import java.util.LinkedList;
import java.util.Queue;
import java.util.Stack;

public class DesafioLista {
    public static void transformar(String entrada) {
        Queue<Character> filaLetras = new LinkedList<>();
        Stack<Character> pilhaDigitos = new Stack<>();

        // 1. Distribui os caracteres
        for (char c : entrada.toCharArray()) {
            if (Character.isLetter(c)) {
                filaLetras.add(c); // Fila mantém a ordem original 
            } else if (Character.isDigit(c)) {
                pilhaDigitos.push(c); // Pilha inverterá a ordem 
            }
        }

        // 2. Monta a saída conforme o exemplo: Letras primeiro, depois Dígitos
        StringBuilder resultado = new StringBuilder();
        
        while (!filaLetras.isEmpty()) {
            resultado.append(filaLetras.poll()).append(" ");
        }
        
        while (!pilhaDigitos.isEmpty()) {
            resultado.append(pilhaDigitos.pop()).append(" ");
        }

        System.out.println("Entrada: " + entrada);
        System.out.println("Saída: " + resultado.toString().trim());
        System.out.println("-------------------------");
    }

    public static void main(String[] args) {
        System.out.println("=== Desafio Lista Alternada ===\n");
        
        // Exemplo A
        transformar("A 1 E 5 T 7 W 8 G");
        
        // Exemplo B
        transformar("3 C 9 H 4 Q 6");
        
        // Exemplo extra
        transformar("X 9 Y 8 Z 7");
    }
}
