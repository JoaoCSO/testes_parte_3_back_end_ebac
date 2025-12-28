package br.com.jcsilva.domain;

import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Entidade de Auditoria de Vendas para MongoDB
 */
public class AuditoriaVenda {

    private String id;
    private String codigoVenda;
    private String statusAnterior;
    private String statusNovo;
    private BigDecimal valorTotal;
    private String clienteCpf;
    private String clienteNome;
    private LocalDateTime dataAlteracao;
    private String usuarioAlteracao;
    private String motivoAlteracao;

    public AuditoriaVenda() {
        this.dataAlteracao = LocalDateTime.now();
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getCodigoVenda() {
        return codigoVenda;
    }

    public void setCodigoVenda(String codigoVenda) {
        this.codigoVenda = codigoVenda;
    }

    public String getStatusAnterior() {
        return statusAnterior;
    }

    public void setStatusAnterior(String statusAnterior) {
        this.statusAnterior = statusAnterior;
    }

    public String getStatusNovo() {
        return statusNovo;
    }

    public void setStatusNovo(String statusNovo) {
        this.statusNovo = statusNovo;
    }

    public BigDecimal getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(BigDecimal valorTotal) {
        this.valorTotal = valorTotal;
    }

    public String getClienteCpf() {
        return clienteCpf;
    }

    public void setClienteCpf(String clienteCpf) {
        this.clienteCpf = clienteCpf;
    }

    public String getClienteNome() {
        return clienteNome;
    }

    public void setClienteNome(String clienteNome) {
        this.clienteNome = clienteNome;
    }

    public LocalDateTime getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(LocalDateTime dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }

    public String getUsuarioAlteracao() {
        return usuarioAlteracao;
    }

    public void setUsuarioAlteracao(String usuarioAlteracao) {
        this.usuarioAlteracao = usuarioAlteracao;
    }

    public String getMotivoAlteracao() {
        return motivoAlteracao;
    }

    public void setMotivoAlteracao(String motivoAlteracao) {
        this.motivoAlteracao = motivoAlteracao;
    }

    @Override
    public String toString() {
        return "AuditoriaVenda{" +
                "codigoVenda='" + codigoVenda + '\'' +
                ", statusAnterior='" + statusAnterior + '\'' +
                ", statusNovo='" + statusNovo + '\'' +
                ", dataAlteracao=" + dataAlteracao +
                '}';
    }
}