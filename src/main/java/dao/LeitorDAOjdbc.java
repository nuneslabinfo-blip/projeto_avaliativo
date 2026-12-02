package dao;

import banco.Conexao;
import entidades.Leitor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** Implementação JDBC (PostgreSQL) de {@link LeitorDAO}. */
public class LeitorDAOjdbc implements LeitorDAO {

    private Leitor mapear(ResultSet rs) throws SQLException {
        return new Leitor(rs.getInt("id"), rs.getString("nome"), rs.getString("email"));
    }

    @Override
    public void inserir(Leitor l) throws SQLException {
        String sql = "INSERT INTO usuarios (nome, email) VALUES (?, ?)";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getNome());
            stmt.setString(2, l.getEmail());
            stmt.executeUpdate();
        }
    }

    @Override
    public Leitor buscarPorId(int codigo) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public List<Leitor> listarTodos() throws SQLException {
        List<Leitor> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios ORDER BY id";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {
            while (rs.next()) lista.add(mapear(rs));
        }
        return lista;
    }

    @Override
    public void atualizar(Leitor l) throws SQLException {
        String sql = "UPDATE usuarios SET nome = ?, email = ? WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, l.getNome());
            stmt.setString(2, l.getEmail());
            stmt.setInt(3, l.getCodigo());
            stmt.executeUpdate();
        }
    }

    @Override
    public void excluir(int codigo) throws SQLException {
        String sql = "DELETE FROM usuarios WHERE id = ?";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, codigo);
            stmt.executeUpdate();
        }
    }

    @Override
    public List<Leitor> buscar(String termo) throws SQLException {
        List<Leitor> lista = new ArrayList<>();
        String sql = "SELECT * FROM usuarios WHERE nome ILIKE ? OR email ILIKE ? ORDER BY id";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + termo + "%");
            stmt.setString(2, "%" + termo + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) lista.add(mapear(rs));
            }
        }
        return lista;
    }

    @Override
    public Leitor buscarPorNome(String nome) throws SQLException {
        String sql = "SELECT * FROM usuarios WHERE nome ILIKE ? ORDER BY id LIMIT 1";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nome);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? mapear(rs) : null;
            }
        }
    }

    @Override
    public List<String> sugerirNomes(String termo) throws SQLException {
        List<String> lista = new ArrayList<>();
        String sql = "SELECT nome FROM usuarios WHERE nome ILIKE ? ORDER BY nome LIMIT 8";
        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, "%" + termo + "%");
            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) lista.add(rs.getString("nome"));
            }
        }
        return lista;
    }
}