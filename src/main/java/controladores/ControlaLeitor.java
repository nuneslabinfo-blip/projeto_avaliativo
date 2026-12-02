package controladores;

import apoio.Mensagem;
import dao.LeitorDAO;
import dao.LeitorDAOjdbc;
import entidades.Leitor;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ControlaLeitor {

    private final LeitorDAO leitorDAO = new LeitorDAOjdbc();

    public List<Leitor> listar() {
        try {
            return leitorDAO.listarTodos();
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao listar usuários.");
            return new ArrayList<>();
        }
    }

    /** Termo vazio devolve a lista completa. */
    public List<Leitor> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return listar();
        }
        try {
            return leitorDAO.buscar(termo);
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao buscar usuários.");
            return new ArrayList<>();
        }
    }

    public boolean salvar(String nome, String email) {
        try {
            leitorDAO.inserir(new Leitor(nome, email));
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao cadastrar usuário.");
            return false;
        }
    }

    public boolean atualizar(int codigo, String nome, String email) {
        try {
            leitorDAO.atualizar(new Leitor(codigo, nome, email));
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao atualizar usuário.");
            return false;
        }
    }

    public boolean remover(int codigo) {
        try {
            leitorDAO.excluir(codigo);
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao remover usuário.");
            return false;
        }
    }

    /** Usado pelo autocompletar: erro não abre diálogo a cada tecla. */
    public List<String> sugerirNomes(String termo) {
        try {
            return leitorDAO.sugerirNomes(termo);
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar sugestões: " + ex.getMessage());
            return new ArrayList<>();
        }
    }
}