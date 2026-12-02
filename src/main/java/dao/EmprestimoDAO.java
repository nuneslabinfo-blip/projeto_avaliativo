package dao;

import entidades.Emprestimo;
import java.sql.SQLException;
import java.util.List;

public interface EmprestimoDAO {

    void inserir(Emprestimo e) throws SQLException;

    Emprestimo buscarPorId(int codigo) throws SQLException;

    List<Emprestimo> listarTodos() throws SQLException;

    void atualizar(Emprestimo e) throws SQLException;

    void excluir(int codigo) throws SQLException;
}