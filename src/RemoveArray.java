import java.util.Arrays;

public class RemoveArray {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};
        int posicaoParaRemover = 2; // Queremos remover o '30' (índice 2)
        int tamanhoAtual = 5;

        System.out.println("Array original: " + Arrays.toString(arr));
        System.out.println("Removendo o elemento na posição: " + posicaoParaRemover + " (Valor: " + arr[posicaoParaRemover] + ")");

        // Desloca os elementos à esquerda a partir da posição informada
        for (int i = posicaoParaRemover; i < tamanhoAtual - 1; i++) {
            arr[i] = arr[i + 1];
        }
        
        // Opcional: zerar a última posição que ficou "sobrando"
        arr[tamanhoAtual - 1] = 0;
        tamanhoAtual--;

        // Imprime o resultado: [10, 20, 40, 50, 0]
        System.out.println("Array após remoção: " + Arrays.toString(arr));
        
        System.out.print("Elementos válidos no array (" + tamanhoAtual + "): [");
        for (int i = 0; i < tamanhoAtual; i++) {
            System.out.print(arr[i] + (i < tamanhoAtual - 1 ? ", " : ""));
        }
        System.out.println("]");
    }
}
