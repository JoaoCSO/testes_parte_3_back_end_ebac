package br.com.jcsilva.dao.mongodb;

import br.com.jcsilva.domain.AuditoriaVenda;
import br.com.jcsilva.exceptions.DAOException;

import java.util.List;

public interface IAuditoriaDAO {

    /**
     * Registra uma auditoria de venda
     */
    void registrar(AuditoriaVenda auditoria) throws DAOException;

    /**
     * Busca auditorias por código de venda
     */
    List<AuditoriaVenda> buscarPorCodigoVenda(String codigoVenda) throws DAOException;

    /**
     * Busca auditorias por CPF do cliente
     */
    List<AuditoriaVenda> buscarPorCliente(String cpf) throws DAOException;

    /**
     * Busca todas as auditorias
     */
    List<AuditoriaVenda> buscarTodas() throws DAOException;

    /**
     * Limpa todas as auditorias
     */
    void limparAuditorias() throws DAOException;
}