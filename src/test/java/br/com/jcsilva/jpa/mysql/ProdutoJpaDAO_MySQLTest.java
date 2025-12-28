package br.com.jcsilva.jpa.mysql;

import br.com.jcsilva.dao.jpa.mysql.ProdutoJpaDAO_MySQL;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.Collection;

import static org.junit.Assert.*;

public class ProdutoJpaDAO_MySQLTest {

    private ProdutoJpaDAO_MySQL produtoDao;

    public ProdutoJpaDAO_MySQLTest() {
        produtoDao = new ProdutoJpaDAO_MySQL();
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
        produto.setDescricao("Produto MySQL");
        produto.setNome("Produto MySQL " + codigo);
        produto.setValor(BigDecimal.valueOf(99.99));
        produto.setEstoque(500);
        return produtoDao.cadastrar(produto);
    }

    @Test
    public void pesquisar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("MYSQL001");
        assertNotNull(produto);

        Produto produtoDB = this.produtoDao.consultar(produto.getCodigo());
        assertNotNull(produtoDB);
        assertEquals(Integer.valueOf(500), produtoDB.getEstoque());

        System.out.println("✅ [MYSQL] Produto consultado: " + produtoDB.getNome());
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("MYSQL002");
        assertNotNull(produto);
        assertEquals(Integer.valueOf(500), produto.getEstoque());

        System.out.println("✅ [MYSQL] Produto cadastrado com ID: " + produto.getId());
    }

    @Test
    public void excluir() throws DAOException, TipoChaveNaoEncontradaException {
        Produto produto = criarProduto("MYSQL003");
        assertNotNull(produto);

        produtoDao.excluir(produto);
        Produto produtoBD = this.produtoDao.consultar(produto.getCodigo());
        assertNull(produtoBD);

        System.out.println("✅ [MYSQL] Produto excluído com sucesso");
    }

    @Test
    public void alterarProduto() throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = criarProduto("MYSQL004");
        produto.setNome("Produto MySQL Alterado");
        produto.setEstoque(750);
        produtoDao.alterar(produto);

        Produto produtoBD = this.produtoDao.consultar(produto.getCodigo());
        assertNotNull(produtoBD);
        assertEquals("Produto MySQL Alterado", produtoBD.getNome());
        assertEquals(Integer.valueOf(750), produtoBD.getEstoque());

        System.out.println("✅ [MYSQL] Produto alterado: " + produtoBD.getNome());
    }

    @Test
    public void buscarTodos() throws DAOException, TipoChaveNaoEncontradaException {
        criarProduto("MYSQL005");
        criarProduto("MYSQL006");

        Collection<Produto> list = produtoDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() >= 2);

        System.out.println("✅ [MYSQL] Total de produtos: " + list.size());
    }
}