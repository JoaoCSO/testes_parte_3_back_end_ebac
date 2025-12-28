package br.com.jcsilva.domain;

import java.time.LocalDateTime;

/**
 * Entidade de Log para MongoDB
 */
public class LogOperacao {

    private String id; // MongoDB usa String como ID
    private String operacao; // INSERT, UPDATE, DELETE, SELECT
    private String entidade; // Cliente, Produto, Venda
    private String chave; // CPF, Codigo, etc
    private String usuario;
    private LocalDateTime dataHora;
    private String banco; // postgres1, postgres2, mysql
    private String detalhes;
    private boolean sucesso;

    public LogOperacao() {
        this.dataHora = LocalDateTime.now();
        this.sucesso = true;
    }

    // Getters e Setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    public String getEntidade() {
        return entidade;
    }

    public void setEntidade(String entidade) {
        this.entidade = entidade;
    }

    public String getChave() {
        return chave;
    }

    public void setChave(String chave) {
        this.chave = chave;
    }

    public String getUsuario() {
        return usuario;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getBanco() {
        return banco;
    }

    public void setBanco(String banco) {
        this.banco = banco;
    }

    public String getDetalhes() {
        return detalhes;
    }

    public void setDetalhes(String detalhes) {
        this.detalhes = detalhes;
    }

    public boolean isSucesso() {
        return sucesso;
    }

    public void setSucesso(boolean sucesso) {
        this.sucesso = sucesso;
    }

    @Override
    public String toString() {
        return "LogOperacao{" +
                "operacao='" + operacao + '\'' +
                ", entidade='" + entidade + '\'' +
                ", chave='" + chave + '\'' +
                ", banco='" + banco + '\'' +
                ", dataHora=" + dataHora +
                ", sucesso=" + sucesso +
                '}';
    }
}