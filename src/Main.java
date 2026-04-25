public class Main {
    public static void main(String[] args) {
        System.out.println("=== Sistema de Triagem do Hospital ===");
        
        FilaAtendimento triagem = new FilaAtendimento();

        System.out.println("\n--- Chegada de Pacientes ---");
        triagem.chegouPaciente("João da Silva");
        triagem.chegouPaciente("Maria Oliveira");
        triagem.chegouPaciente("Carlos Mendes");

        System.out.println("\n--- Chamando Pacientes ---");
        triagem.chamarProximo(); // Deve chamar João (o primeiro a chegar)
        triagem.chamarProximo(); // Deve chamar Maria

        System.out.println("\n--- Mais pacientes chegando ---");
        triagem.chegouPaciente("Ana Souza");

        System.out.println("\n--- Finalizando o atendimento ---");
        triagem.chamarProximo(); // Deve chamar Carlos
        triagem.chamarProximo(); // Deve chamar Ana
        
        System.out.println("\n--- Tentando chamar com fila vazia ---");
        triagem.chamarProximo(); // Fila deve estar vazia
    }
}
