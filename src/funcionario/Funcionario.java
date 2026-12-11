package funcionario;

public class Funcionario {

    public enum Cargo {
        CAIXA, REPOSITOR, GERENTE
    }

    private int id;
    private String nome;
    private Cargo cargo;

    public Funcionario(String nome, Cargo cargo) {
        this(0, nome, cargo);
    }

    public Funcionario(int id, String nome, Cargo cargo) {
        setId(id);
        setNome(nome);
        setCargo(cargo);
    }

    public void exibirInformacoes() {
        System.out.println("Funcionario");
        System.out.println("Id: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Cargo: " + cargo);
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio");
        }
        this.nome = nome.trim();
    }

    public Cargo getCargo() {
        return cargo;
    }

    public void setCargo(Cargo cargo) {
        if (cargo == null) {
            throw new IllegalArgumentException("Cargo nao pode ser vazio");
        }
        this.cargo = cargo;
    }
}
