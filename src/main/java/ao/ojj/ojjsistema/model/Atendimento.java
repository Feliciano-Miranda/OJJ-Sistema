package ao.ojj.ojjsistema.model;

import java.time.LocalDateTime;

public class Atendimento {
    private int id;
    private String assunto;
    private String descricao;
    private String status;
    private String prioridade;
    private LocalDateTime dataAbertura;
    private int estudanteId;
    private int funcionarioId;
    private String nomeEstudante;
    private String nomeFuncionario;

    public Atendimento() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getAssunto() { return assunto; }
    public void setAssunto(String assunto) { this.assunto = assunto; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getPrioridade() { return prioridade; }
    public void setPrioridade(String prioridade) { this.prioridade = prioridade; }

    public LocalDateTime getDataAbertura() { return dataAbertura; }
    public void setDataAbertura(LocalDateTime dataAbertura) { this.dataAbertura = dataAbertura; }

    public int getEstudanteId() { return estudanteId; }
    public void setEstudanteId(int estudanteId) { this.estudanteId = estudanteId; }

    public int getFuncionarioId() { return funcionarioId; }
    public void setFuncionarioId(int funcionarioId) { this.funcionarioId = funcionarioId; }

    public String getNomeEstudante() { return nomeEstudante; }
    public void setNomeEstudante(String nomeEstudante) { this.nomeEstudante = nomeEstudante; }

    public String getNomeFuncionario() { return nomeFuncionario; }
    public void setNomeFuncionario(String nomeFuncionario) { this.nomeFuncionario = nomeFuncionario; }
}