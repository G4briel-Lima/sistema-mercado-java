package cliente;

import java.util.ArrayList;

public class CadastroCliente {

    private ArrayList<Cliente> clientes;

    public CadastroCliente() {
        clientes = new ArrayList<>();
    }

    public void cadastrar(Cliente cliente) {
        if (cliente == null) {
            throw new IllegalArgumentException("Cliente nao pode ser nulo");
        }
        if (cliente.getId() == 0) {
            cliente.setId(proximoId());
        }
        if (buscarPorId(cliente.getId()) != null) {
            throw new IllegalArgumentException("Ja existe um cliente com esse id");
        }
        clientes.add(cliente);
    }

    public void listar() {
        if (clientes.isEmpty()) {
            System.out.println("Nenhum cliente cadastrado");
            return;
        }
        for (int i = 0; i < clientes.size(); i++) {
            clientes.get(i).exibirInformacoes();
            System.out.println();
        }
    }

    public Cliente buscarPorId(int id) {
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() == id) {
                return clientes.get(i);
            }
        }
        return null;
    }

    public ArrayList<Cliente> buscarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio");
        }
        ArrayList<Cliente> encontrados = new ArrayList<>();
        String busca = nome.trim().toLowerCase();
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getNome().toLowerCase().contains(busca)) {
                encontrados.add(clientes.get(i));
            }
        }
        return encontrados;
    }

    public Cliente buscarPorCpf(String cpf) {
        if (cpf == null || cpf.trim().isEmpty()) {
            throw new IllegalArgumentException("CPF nao pode ser vazio");
        }
        String busca = cpf.trim();
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getCpf().equals(busca)) {
                return clientes.get(i);
            }
        }
        return null;
    }

    private int proximoId() {
        int maior = 0;
        for (int i = 0; i < clientes.size(); i++) {
            if (clientes.get(i).getId() > maior) {
                maior = clientes.get(i).getId();
            }
        }
        return maior + 1;
    }
}
