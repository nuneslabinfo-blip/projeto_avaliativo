package dao;

import entidades.Livro;
import java.sql.SQLException;
import java.util.List;

public interface LivroDAO {

    void inserir(Livro l) throws SQLException;

    Livro buscarPorId(int codigo) throws SQLException;

    List<Livro> listarTodos() throws SQLException;

    void atualizar(Livro l) throws SQLException;

    void excluir(int codigo) throws SQLException;

    List<Livro> buscar(String termo) throws SQLException;

    Livro buscarPorTitulo(String titulo) throws SQLException;

    List<String> sugerirTitulos(String termo) throws SQLException;
}