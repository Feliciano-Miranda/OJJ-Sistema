package ao.ojj.ojjsistema.dao;

import ao.ojj.ojjsistema.model.Historico;
import ao.ojj.ojjsistema.util.ConexaoDB;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class HistoricoDAO {

    public void inserir(Historico historico) throws SQLException {
        String sql = "INSERT INTO historico (acao, descricao, atendimento_id, usuario_id) VALUES (?, ?, ?, ?)";
        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, historico.getAcao());
            ps.setString(2, historico.getDescricao());
            ps.setInt(3, historico.getAtendimentoId());
            ps.setInt(4, historico.getUsuarioId());
            ps.executeUpdate();
        }
    }

    public List<Historico> listarPorAtendimento(int atendimentoId) throws SQLException {
        List<Historico> historicos = new ArrayList<>();
        String sql = """
            SELECT h.*, u.nome AS nome_usuario
            FROM historico h
            JOIN usuario u ON h.usuario_id = u.id
            WHERE h.atendimento_id = ?
            ORDER BY h.data_registo DESC, h.id DESC
        """;

        try (Connection conn = ConexaoDB.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, atendimentoId);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Historico historico = new Historico();
                    historico.setId(rs.getInt("id"));
                    historico.setAcao(rs.getString("acao"));
                    historico.setDescricao(rs.getString("descricao"));
                    Timestamp dataRegisto = rs.getTimestamp("data_registo");
                    if (dataRegisto != null) {
                        historico.setDataRegisto(dataRegisto.toLocalDateTime());
                    }
                    historico.setAtendimentoId(rs.getInt("atendimento_id"));
                    historico.setUsuarioId(rs.getInt("usuario_id"));
                    historico.setNomeUsuario(rs.getString("nome_usuario"));
                    historicos.add(historico);
                }
            }
        }

        return historicos;
    }
}
