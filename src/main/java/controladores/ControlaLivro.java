package controladores;

import apoio.Mensagem;
import dao.LivroDAO;
import dao.LivroDAOjdbc;
import entidades.Livro;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ControlaLivro {

    private final LivroDAO livroDAO = new LivroDAOjdbc();

    public List<Livro> listar() {
        try {
            return livroDAO.listarTodos();
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao listar livros.");
            return new ArrayList<>();
        }
    }

    /** Termo vazio devolve a lista completa. */
    public List<Livro> buscar(String termo) {
        if (termo == null || termo.isBlank()) {
            return listar();
        }
        try {
            return livroDAO.buscar(termo);
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao buscar livros.");
            return new ArrayList<>();
        }
    }

    public boolean salvar(String titulo, String autor) {
        try {
            livroDAO.inserir(new Livro(titulo, autor));
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao cadastrar livro.");
            return false;
        }
    }

    public boolean atualizar(int codigo, String titulo, String autor) {
        try {
            livroDAO.atualizar(new Livro(codigo, titulo, autor));
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao atualizar livro.");
            return false;
        }
    }

    public boolean remover(int codigo) {
        try {
            livroDAO.excluir(codigo);
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao remover livro.");
            return false;
        }
    }

    /** Usado pelo autocompletar: erro não abre diálogo a cada tecla. */
    public List<String> sugerirTitulos(String termo) {
        try {
            return livroDAO.sugerirTitulos(termo);
        } catch (SQLException ex) {
            System.out.println("Erro ao buscar sugestões: " + ex.getMessage());
            return new ArrayList<>();
        }
    }
}