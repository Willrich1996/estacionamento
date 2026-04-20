package Model;

public class Vaga {
    private int id;
    private String tipoDoVeiculo;
    private Long cpfCliente;
    private String opInclusao;
    public enum statusVaga{
        LIVRE,
        OCUPADA,
        RESEVADA
    }
    private statusVaga status;

    public Vaga(int id) {
        this.id = id;
        this.status = statusVaga.LIVRE;
    }
    public void ocuparVaga(String tipo, Long cpf) {
        this.tipoDoVeiculo = tipo;
        this.cpfCliente = cpf;
        this.status = statusVaga.OCUPADA;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipoDoVeiculo() {
        return tipoDoVeiculo;
    }

    public void setTipoDoVeiculo(String tipoDoVeiculo) {
        this.tipoDoVeiculo = tipoDoVeiculo;
    }

    public Long getCpfCliente() {
        return cpfCliente;
    }

    public void setCpfCliente(Long cpfCliente) {
        this.cpfCliente = cpfCliente;
    }

    public String getOpInclusao() {
        return opInclusao;
    }

    public void setOpInclusao(String opInclusao) {
        this.opInclusao = opInclusao;
    }

    public statusVaga getStatus() {
        return status;
    }

    public void setStatus(statusVaga status) {
        this.status = status;
    }
}
