package funcionario;

import java.util.ArrayList;

public class CadastroFuncionario {

    private ArrayList<Funcionario> funcionarios;

    public CadastroFuncionario() {
        funcionarios = new ArrayList<>();
    }

    public void cadastrar(Funcionario funcionario) {
        if (funcionario == null) {
            throw new IllegalArgumentException("Funcionario nao pode ser nulo");
        }
        if (funcionario.getId() == 0) {
            funcionario.setId(proximoId());
        }
        if (buscarPorId(funcionario.getId()) != null) {
            throw new IllegalArgumentException("Ja existe um funcionario com esse id");
        }
        funcionarios.add(funcionario);
    }

    public void listar() {
        if (funcionarios.isEmpty()) {
            System.out.println("Nenhum funcionario cadastrado");
            return;
        }
        for (int i = 0; i < funcionarios.size(); i++) {
            funcionarios.get(i).exibirInformacoes();
            System.out.println();
        }
    }

    public Funcionario buscarPorId(int id) {
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId() == id) {
                return funcionarios.get(i);
            }
        }
        return null;
    }

    public ArrayList<Funcionario> buscarPorNome(String nome) {
        if (nome == null || nome.trim().isEmpty()) {
            throw new IllegalArgumentException("Nome nao pode ser vazio");
        }
        ArrayList<Funcionario> encontrados = new ArrayList<>();
        String busca = nome.trim().toLowerCase();
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getNome().toLowerCase().contains(busca)) {
                encontrados.add(funcionarios.get(i));
            }
        }
        return encontrados;
    }

    private int proximoId() {
        int maior = 0;
        for (int i = 0; i < funcionarios.size(); i++) {
            if (funcionarios.get(i).getId() > maior) {
                maior = funcionarios.get(i).getId();
            }
        }
        return maior + 1;
    }
}
