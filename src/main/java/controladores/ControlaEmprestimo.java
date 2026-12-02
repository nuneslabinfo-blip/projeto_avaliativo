package controladores;

import apoio.Mensagem;
import dao.EmprestimoDAO;
import dao.EmprestimoDAOjdbc;
import dao.LeitorDAO;
import dao.LeitorDAOjdbc;
import dao.LivroDAO;
import dao.LivroDAOjdbc;
import entidades.Emprestimo;
import entidades.Leitor;
import entidades.Livro;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ControlaEmprestimo {

    private final EmprestimoDAO emprestimoDAO = new EmprestimoDAOjdbc();
    private final LeitorDAO leitorDAO = new LeitorDAOjdbc();
    private final LivroDAO livroDAO = new LivroDAOjdbc();

    public List<Emprestimo> listar() {
        try {
            return emprestimoDAO.listarTodos();
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao listar empréstimos.");
            return new ArrayList<>();
        }
    }

    /** Só registra se o usuário e o livro existirem. */
    public boolean registrar(String nomeLeitor, String tituloLivro) {
        if (nomeLeitor == null || nomeLeitor.isBlank()
                || tituloLivro == null || tituloLivro.isBlank()) {
            Mensagem.aviso("Informe o nome do usuário e o título do livro.");
            return false;
        }
        try {
            Leitor leitor = leitorDAO.buscarPorNome(nomeLeitor.trim());
            Livro livro = livroDAO.buscarPorTitulo(tituloLivro.trim());

            if (leitor == null || livro == null) {
                Mensagem.aviso("Usuário ou livro não encontrado.");
                return false;
            }

            emprestimoDAO.inserir(new Emprestimo(leitor.getCodigo(), livro.getCodigo()));
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao registrar empréstimo.");
            return false;
        }
    }

    /** Marca como DEVOLVIDO com a data de hoje; impede devolução duplicada. */
    public boolean devolver(int codigo) {
        try {
            Emprestimo emprestimo = emprestimoDAO.buscarPorId(codigo);
            if (emprestimo == null) {
                Mensagem.aviso("Empréstimo não encontrado.");
                return false;
            }
            if ("DEVOLVIDO".equalsIgnoreCase(emprestimo.getStatus())) {
                Mensagem.aviso("Este empréstimo já foi devolvido.");
                return false;
            }
            emprestimo.setDataDevolucao(LocalDate.now());
            emprestimo.setStatus("DEVOLVIDO");
            emprestimoDAO.atualizar(emprestimo);
            return true;
        } catch (SQLException ex) {
            Mensagem.erro("Erro ao registrar devolução.");
            return false;
        }
    }
}