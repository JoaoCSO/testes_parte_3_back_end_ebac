package br.com.jcsilva.dao.jpa.mysql;

import br.com.jcsilva.dao.jpa.GenericJpaDAO;
import br.com.jcsilva.dao.jpa.postgres2.IClienteJpaDAO;
import br.com.jcsilva.domain.Cliente;

/**
 * DAO de Cliente para MySQL
 */
public class ClienteJpaDAO_MySQL extends GenericJpaDAO<Cliente, Long> implements IClienteJpaDAO {

    public ClienteJpaDAO_MySQL() {
        super();
    }

    @Override
    protected Class<Cliente> getTipoClasse() {
        return Cliente.class;
    }

    @Override
    protected String getNomeCampoChave() {
        return "cpf";
    }

    @Override
    protected String getPersistenceUnitName() {
        return "vendas-online-mysql"; // Banco: MySQL
    }
}