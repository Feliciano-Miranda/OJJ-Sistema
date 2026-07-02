package ao.ojj.ojjsistema.dao;

import ao.ojj.ojjsistema.model.Estudante;
import ao.ojj.ojjsistema.util.ConexaoDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class EstudanteDAO {

    public void inserir(Estudante e) throws SQLException {
        String sql = "INSERT INTO estudante (numero_estudante, curso, ano, telefone, usuario_id) VALUES (?,?,?,?,?)";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNumeroEstudante());
            ps.setString(2, e.getCurso());
            ps.setInt(3, e.getAno());
            ps.setString(4, e.getTelefone());
            ps.setInt(5, e.getUsuarioId());
            ps.executeUpdate();
        }
    }

    public List<Estudante> listar() throws SQLException {
        List<Estudante> lista = new ArrayList<>();
        String sql = "SELECT e.*, u.nome as nome_usuario FROM estudante e JOIN usuario u ON e.usuario_id = u.id";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Estudante e = new Estudante();
                e.setId(rs.getInt("id"));
                e.setNumeroEstudante(rs.getString("numero_estudante"));
                e.setCurso(rs.getString("curso"));
                e.setAno(rs.getInt("ano"));
                e.setTelefone(rs.getString("telefone"));
                e.setUsuarioId(rs.getInt("usuario_id"));
                e.setNomeUsuario(rs.getString("nome_usuario"));
                lista.add(e);
            }
        }
        return lista;
    }

    public Estudante buscarPorId(int id) throws SQLException {
        String sql = "SELECT e.*, u.nome as nome_usuario FROM estudante e JOIN usuario u ON e.usuario_id = u.id WHERE e.id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Estudante e = new Estudante();
                e.setId(rs.getInt("id"));
                e.setNumeroEstudante(rs.getString("numero_estudante"));
                e.setCurso(rs.getString("curso"));
                e.setAno(rs.getInt("ano"));
                e.setTelefone(rs.getString("telefone"));
                e.setUsuarioId(rs.getInt("usuario_id"));
                e.setNomeUsuario(rs.getString("nome_usuario"));
                return e;
            }
        }
        return null;
    }

    public Estudante buscarPorUsuarioId(int usuarioId) throws SQLException {
        String sql = "SELECT e.*, u.nome as nome_usuario FROM estudante e JOIN usuario u ON e.usuario_id = u.id WHERE e.usuario_id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Estudante e = new Estudante();
                e.setId(rs.getInt("id"));
                e.setNumeroEstudante(rs.getString("numero_estudante"));
                e.setCurso(rs.getString("curso"));
                e.setAno(rs.getInt("ano"));
                e.setTelefone(rs.getString("telefone"));
                e.setUsuarioId(rs.getInt("usuario_id"));
                e.setNomeUsuario(rs.getString("nome_usuario"));
                return e;
            }
        }
        return null;
    }

    public void atualizar(Estudante e) throws SQLException {
        String sql = "UPDATE estudante SET numero_estudante=?, curso=?, ano=?, telefone=? WHERE id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, e.getNumeroEstudante());
            ps.setString(2, e.getCurso());
            ps.setInt(3, e.getAno());
            ps.setString(4, e.getTelefone());
            ps.setInt(5, e.getId());
            ps.executeUpdate();
        }
    }

    public void excluir(int id) throws SQLException {
        String sql = "DELETE FROM estudante WHERE id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    public List<Estudante> pesquisar(String termo) throws SQLException {
        List<Estudante> lista = new ArrayList<>();
        String sql = "SELECT e.*, u.nome as nome_usuario FROM estudante e JOIN usuario u ON e.usuario_id = u.id WHERE u.nome LIKE ? OR e.numero_estudante LIKE ?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + termo + "%");
            ps.setString(2, "%" + termo + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Estudante e = new Estudante();
                e.setId(rs.getInt("id"));
                e.setNumeroEstudante(rs.getString("numero_estudante"));
                e.setCurso(rs.getString("curso"));
                e.setAno(rs.getInt("ano"));
                e.setTelefone(rs.getString("telefone"));
                e.setUsuarioId(rs.getInt("usuario_id"));
                e.setNomeUsuario(rs.getString("nome_usuario"));
                lista.add(e);
            }
        }
        return lista;
    }
}
