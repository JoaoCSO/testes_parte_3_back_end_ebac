package br.com.jcsilva.dao.jpa.postgres1;

import br.com.jcsilva.dao.jpa.GenericJpaDAO;
import br.com.jcsilva.dao.jpa.postgres2.IProdutoJpaDAO;
import br.com.jcsilva.domain.Produto;

/**
 * DAO de Produto para PostgreSQL 1 (vendas_online)
 */
public class ProdutoJpaDAO_Postgres1 extends GenericJpaDAO<Produto, String> implements IProdutoJpaDAO {

    public ProdutoJpaDAO_Postgres1() {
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
        return "vendas-online-postgres1"; // Banco: vendas_online
    }
}