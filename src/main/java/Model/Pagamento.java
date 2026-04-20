package Model;

import java.time.LocalDateTime;

public class Pagamento {
    private double valorPago;
    private String formaDePagamento;
    private LocalDateTime horariDePagamento;

    public Pagamento(double valorPago, String formaDePagamento, LocalDateTime horariDePagamento) {
        this.valorPago = valorPago;
        this.formaDePagamento = formaDePagamento;
        this.horariDePagamento = horariDePagamento;
    }
}
