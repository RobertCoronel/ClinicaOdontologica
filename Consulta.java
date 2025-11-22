public class Consulta {
    private String data;
    private Dentista dentista;
    private Paciente paciente;

    public Consulta(String data, Dentista dentista, Paciente paciente) {
        this.data = data;
        this.dentista = dentista;
        this.paciente = paciente;
    }

    public void mostrarDetalhes() {
        System.out.println("\n=== CONSULTA ===");
        System.out.println("Data: " + data);
        System.out.println("\nDentista:");
        dentista.mostrarInfo();
        System.out.println("\nPaciente:");
        paciente.mostrarInfo();
    }
