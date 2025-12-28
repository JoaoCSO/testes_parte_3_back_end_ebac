package br.com.jcsilva.dao.jpa.mysql;

import br.com.jcsilva.dao.jpa.GenericJpaDAO;
import br.com.jcsilva.dao.jpa.postgres2.IProdutoJpaDAO;
import br.com.jcsilva.domain.Produto;

/**
 * DAO de Produto para MySQL
 */
public class ProdutoJpaDAO_MySQL extends GenericJpaDAO<Produto, String> implements IProdutoJpaDAO {

    public ProdutoJpaDAO_MySQL() {
        super();
    }

    @Override
    protected Class<Produto> getTipoClasse() {
        return Produto.class;
    }

    @Override
    protected String getNomeCampoChave() {
        return "codigo";
    }

    @Override
    protected String getPersistenceUnitName() {
        return "vendas-online-mysql"; // Banco: MySQL
    }
}