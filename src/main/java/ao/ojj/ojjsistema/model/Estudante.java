package ao.ojj.ojjsistema.model;

public class Estudante {
    private int id;
    private String numeroEstudante;
    private String curso;
    private int ano;
    private String telefone;
    private int usuarioId;
    private String nomeUsuario;

    public Estudante() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getNumeroEstudante() { return numeroEstudante; }
    public void setNumeroEstudante(String numeroEstudante) { this.numeroEstudante = numeroEstudante; }

    public String getCurso() { return curso; }
    public void setCurso(String curso) { this.curso = curso; }

    public int getAno() { return ano; }
    public void setAno(int ano) { this.ano = ano; }

    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getNomeUsuario() { return nomeUsuario; }
    public void setNomeUsuario(String nomeUsuario) { this.nomeUsuario = nomeUsuario; }
}