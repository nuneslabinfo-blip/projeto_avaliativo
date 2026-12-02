package dao;

import entidades.Leitor;
import java.sql.SQLException;
import java.util.List;

public interface LeitorDAO {

    void inserir(Leitor l) throws SQLException;

    Leitor buscarPorId(int codigo) throws SQLException;

    List<Leitor> listarTodos() throws SQLException;

    void atualizar(Leitor l) throws SQLException;

    void excluir(int codigo) throws SQLException;

    List<Leitor> buscar(String termo) throws SQLException;

    Leitor buscarPorNome(String nome) throws SQLException;

    List<String> sugerirNomes(String termo) throws SQLException;
}