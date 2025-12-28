package br.com.jcsilva.jpa.postgres1;

import br.com.jcsilva.dao.jpa.postgres1.ProdutoJpaDAO_Postgres1;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Collection;

import static org.junit.Assert.*;

public class ProdutoJpaDAO_Postgres1Test {

    private ProdutoJpaDAO_Postgres1 produtoDao;

    public ProdutoJpaDAO_Postgres1Test() {
        produtoDao = new ProdutoJpaDAO_Postgres1();
    }

    @After
    public void end() throws DAOException {
        Collection<Produto> list = produtoDao.buscarTodos();
        list.forEach(prod -> {
            try {
                produtoDao.excluir(prod);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        });
    }

    private Produto criarProduto(String codigo) throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = new Produto();
        produto.setCodigo(codigo);
        produto.setDescricao("Produto Postgres1");
        produto.setNome("Produto Postgres1 " + codigo);
        produto.setValor(BigDecimal.valueOf(50.00));
        produto.setEstoque(200);
        return produtoDao.cadastrar(produto);
    }

    @Test
    public void pesquisar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("PG1_001");
        assertNotNull(produto);

        Produto produtoDB = this.produtoDao.consultar(produto.getCodigo());
        assertNotNull(produtoDB);
        assertEquals(Integer.valueOf(200), produtoDB.getEstoque());

        System.out.println("✅ [POSTGRES1] Produto consultado: " + produtoDB.getNome());
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("PG1_002");
        assertNotNull(produto);
        assertNotNull(produto.getId());
        assertEquals(Integer.valueOf(200), produto.getEstoque());

        System.out.println("✅ [POSTGRES1] Produto cadastrado com ID: " + produto.getId());
    }

    @Test
    public void excluir() throws DAOException, TipoChaveNaoEncontradaException {
        Produto produto = criarProduto("PG1_003");
        assertNotNull(produto);

        produtoDao.excluir(produto);
        Produto produtoBD = this.produtoDao.consultar(produto.getCodigo());
        assertNull(produtoBD);

        System.out.println("✅ [POSTGRES1] Produto excluído com sucesso");
    }

    @Test
    public void alterarProduto() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("PG1_004");
        produto.setNome("Produto Postgres1 Alterado");
        produto.setEstoque(300);
        produtoDao.alterar(produto);

        Produto produtoBD = this.produtoDao.consultar(produto.getCodigo());
        assertNotNull(produtoBD);
        assertEquals("Produto Postgres1 Alterado", produtoBD.getNome());
        assertEquals(Integer.valueOf(300), produtoBD.getEstoque());

        System.out.println("✅ [POSTGRES1] Produto alterado: " + produtoBD.getNome());
    }

    @Test
    public void buscarTodos() throws DAOException, TipoChaveNaoEncontradaException {
        criarProduto("PG1_005");
        criarProduto("PG1_006");

        Collection<Produto> list = produtoDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() >= 2);

        System.out.println("✅ [POSTGRES1] Total de produtos: " + list.size());
    }
}