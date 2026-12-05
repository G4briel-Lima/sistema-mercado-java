package produto;

public abstract class Produto {

    private int id;
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this(0, nome, preco);
    }

    public Produto(int id, String nome, double preco) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
    }

    public abstract void exibirInformacoes();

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
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }
}
