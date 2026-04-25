import java.util.LinkedList;
import java.util.Queue;

public class FilaAtendimento {
    private final Queue<String> fila = new LinkedList<>();

    public void chegouPaciente(String nome) {
        fila.add(nome);
        System.out.println("Paciente " + nome + " entrou na fila.");
    }

    public void chamarProximo() {
        if (fila.isEmpty()) {
            System.out.println("Não há pacientes na fila.");
        } else {
            System.out.println("Chamando: " + fila.poll());
        }
    }
}
