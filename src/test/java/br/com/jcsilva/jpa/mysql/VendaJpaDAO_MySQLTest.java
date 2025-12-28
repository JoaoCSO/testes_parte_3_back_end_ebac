package br.com.jcsilva.jpa.mysql;

import br.com.jcsilva.dao.jpa.mysql.ClienteJpaDAO_MySQL;
import br.com.jcsilva.dao.jpa.mysql.ProdutoJpaDAO_MySQL;
import br.com.jcsilva.dao.jpa.mysql.VendaJpaDAO_MySQL;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.domain.Produto;
import br.com.jcsilva.domain.Venda;
import br.com.jcsilva.domain.Venda.Status;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.time.Instant;
import java.util.Collection;

import static org.junit.Assert.*;

public class VendaJpaDAO_MySQLTest {

    private VendaJpaDAO_MySQL vendaDao;
    private ClienteJpaDAO_MySQL clienteDao;
    private ProdutoJpaDAO_MySQL produtoDao;
    private Cliente cliente;
    private Produto produto;

    public VendaJpaDAO_MySQLTest() {
        vendaDao = new VendaJpaDAO_MySQL();
        clienteDao = new ClienteJpaDAO_MySQL();
        produtoDao = new ProdutoJpaDAO_MySQL();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException, DAOException {
        this.cliente = cadastrarCliente();
        this.produto = cadastrarProduto("MYSQL_PROD", BigDecimal.valueOf(25.00));
    }

    @After
    public void end() throws DAOException {
        excluirVendas();
        excluirProdutos();
        clienteDao.excluir(this.cliente);
    }

    private void excluirVendas() throws DAOException {
        Collection<Venda> list = vendaDao.buscarTodos();
        for (Venda venda : list) {
            vendaDao.excluir(venda);
        }
    }

    private void excluirProdutos() throws DAOException {
        Collection<Produto> list = produtoDao.buscarTodos();
        for (Produto prod : list) {
            produtoDao.excluir(prod);
        }
    }

    private Produto cadastrarProduto(String codigo, BigDecimal valor)
            throws TipoChaveNaoEncontradaException, DAOException {
        Produto produto = new Produto();
        produto.setCodigo(codigo);
        produto.setDescricao("Produto Teste MySQL");
        produto.setNome("Produto Teste MySQL");
        produto.setValor(valor);
        produto.setEstoque(150);
        return produtoDao.cadastrar(produto);
    }

    private Cliente cadastrarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = new Cliente();
        cliente.setCpf(40506070809L);
        cliente.setNome("Cliente Venda MySQL");
        cliente.setCidade("Belo Horizonte");
        cliente.setEnd("Av MySQL");
        cliente.setEstado("MG");
        cliente.setNumero(300);
        cliente.setTel(31912345678L);
        cliente.setEmail("venda_mysql@test.com");
        return clienteDao.cadastrar(cliente);
    }

    private Venda criarVenda(String codigo) {
        Venda venda = new Venda();
        venda.setCodigo(codigo);
        venda.setDataVenda(Instant.now());
        venda.setCliente(this.cliente);
        venda.setStatus(Status.INICIADA);
        venda.adicionarProduto(this.produto, 3);
        return venda;
    }

    @Test
    public void pesquisar() throws TipoChaveNaoEncontradaException, DAOException {
        Venda venda = criarVenda("VMYSQL_001");
        vendaDao.cadastrar(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(venda.getCodigo());
        assertNotNull(vendaConsultada);
        assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());

        System.out.println("✅ [MYSQL] Venda consultada: " + vendaConsultada.getCodigo());
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Venda venda = criarVenda("VMYSQL_002");
        vendaDao.cadastrar(venda);
        assertNotNull(venda);
        assertNotNull(venda.getId());

        assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(75.00)));
        assertTrue(venda.getStatus().equals(Status.INICIADA));

        System.out.println("✅ [MYSQL] Venda cadastrada com ID: " + venda.getId());
    }

    @Test
    public void cancelarVenda() throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "VMYSQL_003";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);

        vendaDao.cancelarVenda(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(Status.CANCELADA, vendaConsultada.getStatus());

        System.out.println("✅ [MYSQL] Venda cancelada: " + vendaConsultada.getCodigo());
    }

    @Test
    public void finalizarVenda() throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "VMYSQL_004";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);

        vendaDao.finalizarVenda(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(Status.CONCLUIDA, vendaConsultada.getStatus());

        System.out.println("✅ [MYSQL] Venda finalizada: " + vendaConsultada.getCodigo());
    }
}