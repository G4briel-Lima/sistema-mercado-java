package produto;

public abstract class Produto {

    private int id;
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this(0, nome, preco);
    }

    public Produto(int id, String nome, double preco) {
        setId(id);
        setNome(nome);
        setPreco(preco);
    }

    public abstract void exibirInformacoes();

    public void exibirInformacoes(boolean resumido) {
        if (resumido) {
            exibirDadosComuns();
        } else {
            exibirInformacoes();
        }
    }

    protected void exibirDadosComuns() {
        System.out.println("Id: " + id);
        System.out.println("Nome: " + nome);
        System.out.println("Preco: " + preco);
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

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco < 0) {
            throw new IllegalArgumentException("Preco nao pode ser negativo");
        }
        this.preco = preco;
    }
}
