package menu;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

import cliente.CadastroCliente;
import cliente.Cliente;
import estoque.Estoque;
import estoque.MovimentacaoEstoque;
import funcionario.CadastroFuncionario;
import funcionario.Funcionario;
import pagamento.FormaPagamento;
import pagamento.PagamentoCartao;
import pagamento.PagamentoDinheiro;
import pagamento.PagamentoPix;
import produto.CadastroProduto;
import produto.Produto;
import produto.ProdutoComValidade;
import produto.ProdutoRefrigerado;
import produto.ProdutoSemValidade;
import venda.Venda;

public class Menu {

    private static Scanner scanner = new Scanner(System.in);
    private static CadastroProduto cadastroProduto = new CadastroProduto();
    private static CadastroCliente cadastroCliente = new CadastroCliente();
    private static CadastroFuncionario cadastroFuncionario = new CadastroFuncionario();

    public static void main(String[] args) {
        boolean executando = true;
        while (executando) {
            mostrarMenu();
            int opcao = lerInteiro("Opcao: ");
            try {
                switch (opcao) {
                    case 1:
                        cadastrarProduto();
                        break;
                    case 2:
                        cadastroProduto.listar();
                        break;
                    case 3:
                        buscarProduto();
                        break;
                    case 4:
                        cadastrarCliente();
                        break;
                    case 5:
                        cadastroCliente.listar();
                        break;
                    case 6:
                        buscarCliente();
                        break;
                    case 7:
                        cadastrarFuncionario();
                        break;
                    case 8:
                        cadastroFuncionario.listar();
                        break;
                    case 9:
                        buscarFuncionario();
                        break;
                    case 10:
                        realizarVenda();
                        break;
                    case 0:
                        executando = false;
                        break;
                    default:
                        System.out.println("Opcao invalida");
                }
            } catch (RuntimeException e) {
                System.out.println(e.getMessage());
            }
        }
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("--- Sistema de Mercado ---");
        System.out.println("1 - Cadastrar produto");
        System.out.println("2 - Listar produtos");
        System.out.println("3 - Buscar produto");
        System.out.println("4 - Cadastrar cliente");
        System.out.println("5 - Listar clientes");
        System.out.println("6 - Buscar cliente");
        System.out.println("7 - Cadastrar funcionario");
        System.out.println("8 - Listar funcionarios");
        System.out.println("9 - Buscar funcionario");
        System.out.println("10 - Realizar venda");
        System.out.println("0 - Sair");
    }

    private static void cadastrarProduto() {
        System.out.println("1 - Sem validade");
        System.out.println("2 - Com validade");
        System.out.println("3 - Refrigerado");
        int tipo = lerInteiro("Tipo: ");
        String nome = lerTexto("Nome: ");
        double preco = lerDouble("Preco: ");

        Produto produto;
        if (tipo == 1) {
            produto = new ProdutoSemValidade(nome, preco);
        } else if (tipo == 2) {
            produto = new ProdutoComValidade(nome, preco, lerData());
        } else if (tipo == 3) {
            LocalDate data = lerData();
            double temperatura = lerDouble("Temperatura: ");
            produto = new ProdutoRefrigerado(nome, preco, data, temperatura);
        } else {
            System.out.println("Tipo invalido");
            return;
        }

        int quantidade = lerInteiro("Quantidade: ");
        if (quantidade < 0) {
            System.out.println("Quantidade nao pode ser negativa");
            return;
        }

        cadastroProduto.cadastrar(produto);
        MovimentacaoEstoque movimentacao = Estoque.getEstoque().getMovimentacao();
        movimentacao.addProduto(produto);
        if (quantidade > 0) {
            movimentacao.addQuantidadeById(produto.getId(), quantidade);
        }
        System.out.println("Produto cadastrado com id " + produto.getId());
    }

    private static void buscarProduto() {
        String nome = lerTexto("Nome: ");
        ArrayList<Produto> encontrados = cadastroProduto.buscarPorNome(nome);
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum produto encontrado");
            return;
        }
        for (int i = 0; i < encontrados.size(); i++) {
            encontrados.get(i).exibirInformacoes();
            System.out.println();
        }
    }

    private static void cadastrarCliente() {
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        String telefone = lerTexto("Telefone: ");
        Cliente cliente = new Cliente(nome, cpf, telefone);
        cadastroCliente.cadastrar(cliente);
        System.out.println("Cliente cadastrado com id " + cliente.getId());
    }

    private static void buscarCliente() {
        String nome = lerTexto("Nome: ");
        ArrayList<Cliente> encontrados = cadastroCliente.buscarPorNome(nome);
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum cliente encontrado");
            return;
        }
        for (int i = 0; i < encontrados.size(); i++) {
            encontrados.get(i).exibirInformacoes();
            System.out.println();
        }
    }

    private static void cadastrarFuncionario() {
        String nome = lerTexto("Nome: ");
        System.out.println("1 - Caixa");
        System.out.println("2 - Repositor");
        System.out.println("3 - Gerente");
        int tipo = lerInteiro("Cargo: ");
        Funcionario.Cargo cargo;
        if (tipo == 1) {
            cargo = Funcionario.Cargo.CAIXA;
        } else if (tipo == 2) {
            cargo = Funcionario.Cargo.REPOSITOR;
        } else if (tipo == 3) {
            cargo = Funcionario.Cargo.GERENTE;
        } else {
            System.out.println("Cargo invalido");
            return;
        }
        Funcionario funcionario = new Funcionario(nome, cargo);
        cadastroFuncionario.cadastrar(funcionario);
        System.out.println("Funcionario cadastrado com id " + funcionario.getId());
    }

    private static void buscarFuncionario() {
        String nome = lerTexto("Nome: ");
        ArrayList<Funcionario> encontrados = cadastroFuncionario.buscarPorNome(nome);
        if (encontrados.isEmpty()) {
            System.out.println("Nenhum funcionario encontrado");
            return;
        }
        for (int i = 0; i < encontrados.size(); i++) {
            encontrados.get(i).exibirInformacoes();
            System.out.println();
        }
    }

    private static void realizarVenda() {
        cadastroCliente.listar();
        int idCliente = lerInteiro("Id do cliente: ");
        Cliente cliente = cadastroCliente.buscarPorId(idCliente);
        if (cliente == null) {
            System.out.println("Cliente nao encontrado");
            return;
        }

        ArrayList<Produto> produtos = new ArrayList<>();
        ArrayList<Integer> quantidades = new ArrayList<>();
        double soma = 0;

        while (true) {
            int idProduto = lerInteiro("Id do produto (0 encerra): ");
            if (idProduto == 0) {
                break;
            }
            Produto produto = cadastroProduto.buscarPorId(idProduto);
            if (produto == null) {
                System.out.println("Produto nao encontrado");
                continue;
            }
            int disponivel = Estoque.getEstoque().getMovimentacao().getQuantidadeById(idProduto);
            System.out.println("Disponivel: " + disponivel);
            int quantidade = lerInteiro("Quantidade: ");
            if (quantidade <= 0) {
                System.out.println("Quantidade invalida");
                continue;
            }
            produtos.add(produto);
            quantidades.add(quantidade);
            soma = soma + produto.getPreco() * quantidade;
        }

        if (produtos.isEmpty()) {
            System.out.println("Venda sem itens");
            return;
        }

        System.out.println("1 - Dinheiro");
        System.out.println("2 - Pix");
        System.out.println("3 - Cartao de debito");
        System.out.println("4 - Cartao de credito");
        int tipoPagamento = lerInteiro("Pagamento: ");
        FormaPagamento forma = criarPagamento(tipoPagamento, soma);
        if (forma == null) {
            return;
        }

        Venda venda = new Venda(cliente, forma);
        for (int i = 0; i < produtos.size(); i++) {
            venda.adicionarItem(produtos.get(i), quantidades.get(i));
        }
        System.out.println("Total: " + venda.getTotal());
        venda.finalizar();
        System.out.println("Venda finalizada");
        if (forma instanceof PagamentoDinheiro) {
            PagamentoDinheiro dinheiro = (PagamentoDinheiro) forma;
            System.out.println("Troco: " + dinheiro.calcularTroco(venda.getTotal()));
        }
    }

    private static FormaPagamento criarPagamento(int tipo, double soma) {
        if (tipo == 1) {
            double valor = lerDouble("Valor recebido: ");
            if (valor < soma) {
                System.out.println("Valor insuficiente");
                return null;
            }
            return new PagamentoDinheiro(valor);
        }
        if (tipo == 2) {
            return new PagamentoPix();
        }
        if (tipo == 3) {
            return new PagamentoCartao(PagamentoCartao.TipoCartao.DEBITO);
        }
        if (tipo == 4) {
            int parcelas = lerInteiro("Parcelas: ");
            return new PagamentoCartao(PagamentoCartao.TipoCartao.CREDITO, parcelas);
        }
        System.out.println("Pagamento invalido");
        return null;
    }

    private static LocalDate lerData() {
        int dia = lerInteiro("Dia: ");
        int mes = lerInteiro("Mes: ");
        int ano = lerInteiro("Ano: ");
        return LocalDate.of(ano, mes, dia);
    }

    private static String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine();
    }

    private static int lerInteiro(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero");
            }
        }
    }

    private static double lerDouble(String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                String texto = scanner.nextLine().trim().replace(',', '.');
                return Double.parseDouble(texto);
            } catch (NumberFormatException e) {
                System.out.println("Digite um numero");
            }
        }
    }
}
