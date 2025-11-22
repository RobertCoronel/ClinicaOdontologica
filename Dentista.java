public class Dentista extends Pessoa {
    private String cro;

    public Dentista(String nome, String cpf, String cro) {
        super(nome, cpf);
        this.cro = cro;
    }

    @Override
    public String toString() {
        return super.toString() + ", CRO: " + cro;
    }
    
}
