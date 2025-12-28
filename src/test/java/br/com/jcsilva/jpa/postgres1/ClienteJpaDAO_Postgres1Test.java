package br.com.jcsilva.jpa.postgres1;

import br.com.jcsilva.dao.jpa.postgres1.ClienteJpaDAO_Postgres1;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.util.Collection;

import static org.junit.Assert.*;

public class ClienteJpaDAO_Postgres1Test {

    private ClienteJpaDAO_Postgres1 clienteDao;

    public ClienteJpaDAO_Postgres1Test() {
        clienteDao = new ClienteJpaDAO_Postgres1();
    }

    @After
    public void end() throws DAOException {
        Collection<Cliente> list = clienteDao.buscarTodos();
        list.forEach(cli -> {
            try {
                clienteDao.excluir(cli);
            } catch (DAOException e) {
                e.printStackTrace();
            }
        });
    }

    private Cliente criarCliente(Long cpf) {
        Cliente cliente = new Cliente();
        cliente.setCpf(cpf);
        cliente.setNome("Cliente Postgres1");
        cliente.setCidade("Rio de Janeiro");
        cliente.setEnd("Rua Postgres1");
        cliente.setEstado("RJ");
        cliente.setNumero(100);
        cliente.setTel(21999999999L);
        cliente.setEmail("postgres1@test.com");
        return cliente;
    }

    @Test
    public void pesquisarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(11111111111L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);
        assertEquals(cliente.getCpf(), clienteConsultado.getCpf());
        assertEquals("postgres1@test.com", clienteConsultado.getEmail());

        System.out.println("✅ [POSTGRES1] Cliente consultado: " + clienteConsultado.getNome());
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(22222222222L);
        Cliente clienteCadastrado = clienteDao.cadastrar(cliente);
        assertNotNull(clienteCadastrado);
        assertNotNull(clienteCadastrado.getId());

        System.out.println("✅ [POSTGRES1] Cliente cadastrado com ID: " + clienteCadastrado.getId());
    }

    @Test
    public void excluirCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(33333333333L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);

        clienteDao.excluir(cliente);
        clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNull(clienteConsultado);

        System.out.println("✅ [POSTGRES1] Cliente excluído com sucesso");
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(44444444444L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);

        clienteConsultado.setNome("Cliente Alterado Postgres1");
        clienteConsultado.setEmail("alterado_pg1@test.com");
        clienteDao.alterar(clienteConsultado);

        Cliente clienteAlterado = clienteDao.consultar(clienteConsultado.getCpf());
        assertNotNull(clienteAlterado);
        assertEquals("Cliente Alterado Postgres1", clienteAlterado.getNome());
        assertEquals("alterado_pg1@test.com", clienteAlterado.getEmail());

        System.out.println("✅ [POSTGRES1] Cliente alterado: " + clienteAlterado.getNome());
    }

    @Test
    public void buscarTodos() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente1 = criarCliente(55555555555L);
        clienteDao.cadastrar(cliente1);

        Cliente cliente2 = criarCliente(66666666666L);
        clienteDao.cadastrar(cliente2);

        Collection<Cliente> list = clienteDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() >= 2);

        System.out.println("✅ [POSTGRES1] Total de clientes: " + list.size());
    }
}