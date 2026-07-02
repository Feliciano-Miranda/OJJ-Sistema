package ao.ojj.ojjsistema.dao;

import ao.ojj.ojjsistema.model.Atendimento;
import ao.ojj.ojjsistema.util.ConexaoDB;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AtendimentoDAO {

    public int inserir(Atendimento a) throws SQLException {
        String sql = "INSERT INTO atendimento (assunto, descricao, status, prioridade, estudante_id, funcionario_id) VALUES (?,?,?,?,?,?)";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, a.getAssunto());
            ps.setString(2, a.getDescricao());
            ps.setString(3, a.getStatus());
            ps.setString(4, a.getPrioridade());
            ps.setInt(5, a.getEstudanteId());
            if (a.getFuncionarioId() > 0) {
                ps.setInt(6, a.getFuncionarioId());
            } else {
                ps.setNull(6, Types.INTEGER);
            }
            ps.executeUpdate();

            try (ResultSet rs = ps.getGeneratedKeys()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        throw new SQLException("Nao foi possivel obter o ID do atendimento inserido.");
    }

    public List<Atendimento> listar() throws SQLException {
        List<Atendimento> lista = new ArrayList<>();
        String sql = """
            SELECT a.*, u1.nome as nome_estudante, u2.nome as nome_funcionario
            FROM atendimento a
            JOIN estudante e ON a.estudante_id = e.id
            JOIN usuario u1 ON e.usuario_id = u1.id
            LEFT JOIN funcionario f ON a.funcionario_id = f.id
            LEFT JOIN usuario u2 ON f.usuario_id = u2.id
            ORDER BY a.data_abertura DESC
        """;
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(mapearAtendimento(rs));
            }
        }
        return lista;
    }

    public List<Atendimento> listarPorUsuarioEstudante(int usuarioId) throws SQLException {
        List<Atendimento> lista = new ArrayList<>();
        String sql = """
            SELECT a.*, u1.nome as nome_estudante, u2.nome as nome_funcionario
            FROM atendimento a
            JOIN estudante e ON a.estudante_id = e.id
            JOIN usuario u1 ON e.usuario_id = u1.id
            LEFT JOIN funcionario f ON a.funcionario_id = f.id
            LEFT JOIN usuario u2 ON f.usuario_id = u2.id
            WHERE e.usuario_id = ?
            ORDER BY a.data_abertura DESC
        """;
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, usuarioId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(mapearAtendimento(rs));
                }
            }
        }
        return lista;
    }

    public Atendimento buscarPorId(int id) throws SQLException {
        String sql = """
            SELECT a.*, u1.nome as nome_estudante, u2.nome as nome_funcionario
            FROM atendimento a
            JOIN estudante e ON a.estudante_id = e.id
            JOIN usuario u1 ON e.usuario_id = u1.id
            LEFT JOIN funcionario f ON a.funcionario_id = f.id
            LEFT JOIN usuario u2 ON f.usuario_id = u2.id
            WHERE a.id = ?
        """;
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearAtendimento(rs);
            }
        }
        return null;
    }

    public Atendimento buscarPorIdEUsuarioEstudante(int id, int usuarioId) throws SQLException {
        String sql = """
            SELECT a.*, u1.nome as nome_estudante, u2.nome as nome_funcionario
            FROM atendimento a
            JOIN estudante e ON a.estudante_id = e.id
            JOIN usuario u1 ON e.usuario_id = u1.id
            LEFT JOIN funcionario f ON a.funcionario_id = f.id
            LEFT JOIN usuario u2 ON f.usuario_id = u2.id
            WHERE a.id = ? AND e.usuario_id = ?
        """;
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, id);
            ps.setInt(2, usuarioId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapearAtendimento(rs);
            }
        }
        return null;
    }

    public void atualizarStatus(int id, String status) throws SQLException {
        String sql = "UPDATE atendimento SET status=? WHERE id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, id);
            ps.executeUpdate();
        }
    }

    public void atualizar(Atendimento a) throws SQLException {
        String sql = "UPDATE atendimento SET assunto=?, descricao=?, status=?, prioridade=?, funcionario_id=? WHERE id=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, a.getAssunto());
            ps.setString(2, a.getDescricao());
            ps.setString(3, a.getStatus());
            ps.setString(4, a.getPrioridade());
            if (a.getFuncionarioId() > 0) {
                ps.setInt(5, a.getFuncionarioId());
            } else {
                ps.setNull(5, Types.INTEGER);
            }
            ps.setInt(6, a.getId());
            ps.executeUpdate();
        }
    }

    public int contarPorStatus(String status) throws SQLException {
        String sql = "SELECT COUNT(*) FROM atendimento WHERE status=?";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    public int contarPorStatusEUsuarioEstudante(String status, int usuarioId) throws SQLException {
        String sql = """
            SELECT COUNT(*)
            FROM atendimento a
            JOIN estudante e ON a.estudante_id = e.id
            WHERE a.status=? AND e.usuario_id=?
        """;
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, usuarioId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getInt(1);
        }
        return 0;
    }

    private Atendimento mapearAtendimento(ResultSet rs) throws SQLException {
        Atendimento a = new Atendimento();
        a.setId(rs.getInt("id"));
        a.setAssunto(rs.getString("assunto"));
        a.setDescricao(rs.getString("descricao"));
        a.setStatus(rs.getString("status"));
        a.setPrioridade(rs.getString("prioridade"));
        a.setEstudanteId(rs.getInt("estudante_id"));
        a.setFuncionarioId(rs.getInt("funcionario_id"));
        a.setNomeEstudante(rs.getString("nome_estudante"));
        a.setNomeFuncionario(rs.getString("nome_funcionario"));
        if (rs.getTimestamp("data_abertura") != null) {
            a.setDataAbertura(rs.getTimestamp("data_abertura").toLocalDateTime());
        }
        return a;
    }
}
