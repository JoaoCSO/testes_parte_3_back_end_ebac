package br.com.jcsilva.jpa.postgres1;

import br.com.jcsilva.dao.jpa.postgres1.ClienteJpaDAO_Postgres1;
import br.com.jcsilva.dao.jpa.postgres1.ProdutoJpaDAO_Postgres1;
import br.com.jcsilva.dao.jpa.postgres1.VendaJpaDAO_Postgres1;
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

public class VendaJpaDAO_Postgres1Test {

    private VendaJpaDAO_Postgres1 vendaDao;
    private ClienteJpaDAO_Postgres1 clienteDao;
    private ProdutoJpaDAO_Postgres1 produtoDao;
    private Cliente cliente;
    private Produto produto;

    public VendaJpaDAO_Postgres1Test() {
        vendaDao = new VendaJpaDAO_Postgres1();
        clienteDao = new ClienteJpaDAO_Postgres1();
        produtoDao = new ProdutoJpaDAO_Postgres1();
    }

    @Before
    public void init() throws TipoChaveNaoEncontradaException, DAOException {
        this.cliente = cadastrarCliente();
        this.produto = cadastrarProduto("PG1_PROD", BigDecimal.TEN);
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
        produto.setDescricao("Produto Teste Postgres1");
        produto.setNome("Produto Teste Postgres1");
        produto.setValor(valor);
        produto.setEstoque(100);
        return produtoDao.cadastrar(produto);
    }

    private Cliente cadastrarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = new Cliente();
        cliente.setCpf(10203040506L);
        cliente.setNome("Cliente Venda Postgres1");
        cliente.setCidade("Rio de Janeiro");
        cliente.setEnd("Rua Teste");
        cliente.setEstado("RJ");
        cliente.setNumero(50);
        cliente.setTel(21987654321L);
        cliente.setEmail("venda_pg1@test.com");
        return clienteDao.cadastrar(cliente);
    }

    private Venda criarVenda(String codigo) {
        Venda venda = new Venda();
        venda.setCodigo(codigo);
        venda.setDataVenda(Instant.now());
        venda.setCliente(this.cliente);
        venda.setStatus(Status.INICIADA);
        venda.adicionarProduto(this.produto, 2);
        return venda;
    }

    @Test
    public void pesquisar() throws TipoChaveNaoEncontradaException, DAOException {
        Venda venda = criarVenda("VPG1_001");
        vendaDao.cadastrar(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(venda.getCodigo());
        assertNotNull(vendaConsultada);
        assertEquals(venda.getCodigo(), vendaConsultada.getCodigo());

        System.out.println("✅ [POSTGRES1] Venda consultada: " + vendaConsultada.getCodigo());
    }

    @Test
    public void salvar() throws TipoChaveNaoEncontradaException, DAOException {
        Venda venda = criarVenda("VPG1_002");
        vendaDao.cadastrar(venda);
        assertNotNull(venda);
        assertNotNull(venda.getId());

        assertTrue(venda.getValorTotal().equals(BigDecimal.valueOf(20)));
        assertTrue(venda.getStatus().equals(Status.INICIADA));

        System.out.println("✅ [POSTGRES1] Venda cadastrada com ID: " + venda.getId());
    }

    @Test
    public void cancelarVenda() throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "VPG1_003";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);

        vendaDao.cancelarVenda(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(Status.CANCELADA, vendaConsultada.getStatus());

        System.out.println("✅ [POSTGRES1] Venda cancelada: " + vendaConsultada.getCodigo());
    }

    @Test
    public void finalizarVenda() throws TipoChaveNaoEncontradaException, DAOException {
        String codigoVenda = "VPG1_004";
        Venda venda = criarVenda(codigoVenda);
        vendaDao.cadastrar(venda);
        assertNotNull(venda);

        vendaDao.finalizarVenda(venda);

        Venda vendaConsultada = vendaDao.consultarComCollection(codigoVenda);
        assertEquals(Status.CONCLUIDA, vendaConsultada.getStatus());

        System.out.println("✅ [POSTGRES1] Venda finalizada: " + vendaConsultada.getCodigo());
    }
}