package ao.ojj.ojjsistema.dao;

import ao.ojj.ojjsistema.model.Funcionario;
import ao.ojj.ojjsistema.util.ConexaoDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class FuncionarioDAO {

    public void inserir(Funcionario f) throws SQLException {
        String sql = "INSERT INTO funcionario (cargo, departamento, usuario_id) VALUES (?,?,?)";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getCargo());
            ps.setString(2, f.getDepartamento());
            ps.setInt(3, f.getUsuarioId());
            ps.executeUpdate();
        }
    }

    public List<Funcionario> listar() throws SQLException {
        List<Funcionario> lista = new ArrayList<>();
        String sql = "SELECT f.*, u.nome as nome_usuario, u.email as email_usuario FROM funcionario f JOIN usuario u ON f.usuario_id = u.id";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setCargo(rs.getString("cargo"));
                f.setDepartamento(rs.getString("departamento"));
                f.setUsuarioId(rs.getInt("usuario_id"));
                f.setNomeUsuario(rs.getString("nome_usuario"));
                f.setEmailUsuario(rs.getString("email_usuario"));
                lista.add(f);
            }
        }
        return lista;
    }

    public Funcionario buscarPorId(int id) throws SQLException {
        String sql = "SELECT f.*, u.nome as nome_usuario, u.email as email_usuario FROM funcionario f JOIN usuario u ON f.usuario_id = u.id WHERE f.id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Funcionario f = new Funcionario();
                f.setId(rs.getInt("id"));
                f.setCargo(rs.getString("cargo"));
                f.setDepartamento(rs.getString("departamento"));
                f.setUsuarioId(rs.getInt("usuario_id"));
                f.setNomeUsuario(rs.getString("nome_usuario"));
                f.setEmailUsuario(rs.getString("email_usuario"));
                return f;
            }
        }
        return null;
    }

    public void atualizar(Funcionario f) throws SQLException {
        String sql = "UPDATE funcionario SET cargo=?, departamento=? WHERE id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, f.getCargo());
            ps.setString(2, f.getDepartamento());
            ps.setInt(3, f.getId());
            ps.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM funcionario WHERE id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
