package br.com.jcsilva.dao.jpa.postgres1;

import br.com.jcsilva.dao.jpa.GenericJpaDAO;
import br.com.jcsilva.dao.jpa.postgres2.IClienteJpaDAO;
import br.com.jcsilva.domain.Cliente;

/**
 * DAO de Cliente para PostgreSQL 1 (vendas_online)
 */
public class ClienteJpaDAO_Postgres1 extends GenericJpaDAO<Cliente, Long> implements IClienteJpaDAO {

    public ClienteJpaDAO_Postgres1() {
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
        return "vendas-online-postgres1"; // Banco: vendas_online
    }
}