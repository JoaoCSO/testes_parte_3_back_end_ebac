package br.com.jcsilva.dao.mongodb;

import br.com.jcsilva.domain.LogOperacao;
import br.com.jcsilva.exceptions.DAOException;

import java.time.LocalDateTime;
import java.util.List;

public interface ILogDAO {

    /**
     * Registra um log de operação
     */
    void registrar(LogOperacao log) throws DAOException;

    /**
     * Busca logs por entidade
     */
    List<LogOperacao> buscarPorEntidade(String entidade) throws DAOException;

    /**
     * Busca logs por período
     */
    List<LogOperacao> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) throws DAOException;

    /**
     * Busca logs por banco
     */
    List<LogOperacao> buscarPorBanco(String banco) throws DAOException;

    /**
     * Busca todos os logs
     */
    List<LogOperacao> buscarTodos() throws DAOException;

    /**
     * Limpa todos os logs
     */
    void limparLogs() throws DAOException;
}