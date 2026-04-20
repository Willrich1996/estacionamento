package Model;

public class Operador {
    private String nomeOperador;
    private Long cpfOperador;
    private String senha;
    private boolean ativo;

    public Operador(String nomeOperador, Long cpfOperador, String senha) {
        this.nomeOperador = nomeOperador;
        this.cpfOperador = cpfOperador;
        this.senha = senha;
        this.ativo = true;
    }

    public String getNomeOperador() {
        return nomeOperador;
    }

    public void setNomeOperador(String nomeOperador) {
        this.nomeOperador = nomeOperador;
    }

    public Long getCpfOperador() {
        return cpfOperador;
    }

    public void setCpfOperador(Long cpfOperador) {
        this.cpfOperador = cpfOperador;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void setAtivo(boolean ativo) {
        this.ativo = ativo;
    }
}
