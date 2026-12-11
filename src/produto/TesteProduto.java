package produto;

import java.time.LocalDate;

import cliente.CadastroCliente;
import cliente.Cliente;

public class TesteProduto {

    public static void main(String[] args) {
        Produto[] produtos = new Produto[4];

        produtos[0] = new ProdutoSemValidade(1, "Arroz", 6.50);
        produtos[1] = new ProdutoSemValidade("Acucar", 4.20);
        produtos[2] = new ProdutoComValidade(2, "Leite", 4.90, LocalDate.of(2027, 3, 15));
        produtos[3] = new ProdutoRefrigerado(3, "Iogurte", 3.40, LocalDate.of(2027, 1, 20), 4);

        for (int i = 0; i < produtos.length; i++) {
            produtos[i].exibirInformacoes();
            System.out.println();
        }

        System.out.println("Resumo do iogurte:");
        produtos[3].exibirInformacoes(true);
        System.out.println();
        System.out.println("Completo do iogurte:");
        produtos[3].exibirInformacoes(false);
        System.out.println();

        ProdutoComValidade biscoito = new ProdutoComValidade(5, "Biscoito", 2.50);
        biscoito.exibirInformacoes();
        System.out.println();

        ProdutoRefrigerado manteiga = new ProdutoRefrigerado(6, "Manteiga", 8.00);
        manteiga.exibirInformacoes();
        System.out.println();

        System.out.println("Iogurte e um Produto: " + (produtos[3] instanceof Produto));
        System.out.println("Iogurte e um ProdutoComValidade: " + (produtos[3] instanceof ProdutoComValidade));
        System.out.println("Iogurte e um ProdutoRefrigerado: " + (produtos[3] instanceof ProdutoRefrigerado));
        System.out.println();

        System.out.println("Nome do arroz: " + produtos[0].getNome());
        produtos[0].setPreco(7.10);
        System.out.println("Preco novo do arroz: " + produtos[0].getPreco());

        ProdutoComValidade leite = (ProdutoComValidade) produtos[2];
        System.out.println("Validade do leite: " + leite.getDataValidade());

        ProdutoRefrigerado iogurte = (ProdutoRefrigerado) produtos[3];
        iogurte.setTemperaturaArmazenamento(2);
        System.out.println("Temperatura do iogurte: " + iogurte.getTemperaturaArmazenamento());
        System.out.println();

        try {
            new ProdutoSemValidade("   ", 2);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new ProdutoSemValidade("Feijao", -1);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            produtos[1].setNome("");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new ProdutoComValidade("Queijo", 12.00, LocalDate.of(2020, 1, 1));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new ProdutoRefrigerado("Iogurte", 3.40, LocalDate.of(2027, 1, 20), 25);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();

        Cliente maria = new Cliente(1, "Maria", "12345678900", "11999998888");
        Cliente joao = new Cliente("Joao", "98765432100", "11988887777");

        maria.exibirInformacoes();
        System.out.println();
        joao.exibirInformacoes();
        System.out.println();

        System.out.println("CPF da Maria: " + maria.getCpf());
        maria.setTelefone("11911112222");
        System.out.println("Telefone novo da Maria: " + maria.getTelefone());

        try {
            new Cliente(2, " ", "12345678900", "11999990000");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            new Cliente(3, "Ana", "", "11999990000");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        try {
            joao.setTelefone(null);
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        System.out.println("Cadastro de produtos:");
        CadastroProduto cadastroProduto = new CadastroProduto();
        cadastroProduto.cadastrar(new ProdutoSemValidade("Feijao", 8.00));
        cadastroProduto.cadastrar(new ProdutoComValidade("Leite condensado", 5.00, LocalDate.of(2027, 5, 1)));
        cadastroProduto.listar();

        Produto encontrado = cadastroProduto.buscarPorNome("feijao").get(0);
        System.out.println("Busca por nome: " + encontrado.getNome());
        System.out.println("Busca por id: " + cadastroProduto.buscarPorId(1).getNome());

        try {
            cadastroProduto.cadastrar(new ProdutoSemValidade(1, "Arroz", 6.00));
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }

        System.out.println();
        System.out.println("Cadastro de clientes:");
        CadastroCliente cadastroCliente = new CadastroCliente();
        cadastroCliente.cadastrar(new Cliente("Ana", "11122233344", "11977776666"));
        cadastroCliente.listar();
        System.out.println("Busca por nome: " + cadastroCliente.buscarPorNome("ana").get(0).getNome());
        System.out.println("Busca por CPF: " + cadastroCliente.buscarPorCpf("11122233344").getNome());
    }
}
