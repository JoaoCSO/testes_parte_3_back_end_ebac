package br.com.jcsilva.dao.jpa.postgres2;

import br.com.jcsilva.dao.jpa.GenericJpaDAO;
import br.com.jcsilva.domain.Cliente;

public class ClienteJpaDAO extends GenericJpaDAO<Cliente, Long> implements IClienteJpaDAO {

    public ClienteJpaDAO() {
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
}