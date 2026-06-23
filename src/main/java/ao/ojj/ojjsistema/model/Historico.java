package ao.ojj.ojjsistema.model;

import java.time.LocalDateTime;

public class Historico {
    private int id;
    private String acao;
    private String descricao;
    private LocalDateTime dataRegisto;
    private int atendimentoId;
    private int usuarioId;
    private String nomeUsuario;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public LocalDateTime getDataRegisto() { return dataRegisto; }
    public void setDataRegisto(LocalDateTime dataRegisto) { this.dataRegisto = dataRegisto; }

    public int getAtendimentoId() { return atendimentoId; }
    public void setAtendimentoId(int atendimentoId) { this.atendimentoId = atendimentoId; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }
}
