package br.com.jcsilva.jpa.mysql;

import br.com.jcsilva.dao.jpa.mysql.ClienteJpaDAO_MySQL;
import br.com.jcsilva.domain.Cliente;
import br.com.jcsilva.exceptions.DAOException;
import br.com.jcsilva.exceptions.TipoChaveNaoEncontradaException;
import org.junit.After;
import org.junit.Assert;
import org.junit.Test;

import java.util.Collection;

import static org.junit.Assert.*;

public class ClienteJpaDAO_MySQLTest {

    private ClienteJpaDAO_MySQL clienteDao;

    public ClienteJpaDAO_MySQLTest() {
        clienteDao = new ClienteJpaDAO_MySQL();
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
        cliente.setNome("Cliente MySQL");
        cliente.setCidade("Belo Horizonte");
        cliente.setEnd("Rua MySQL");
        cliente.setEstado("MG");
        cliente.setNumero(200);
        cliente.setTel(31999999999L);
        cliente.setEmail("mysql@test.com");
        return cliente;
    }

    @Test
    public void pesquisarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(77777777777L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);
        assertEquals(cliente.getCpf(), clienteConsultado.getCpf());
        assertEquals("mysql@test.com", clienteConsultado.getEmail());

        System.out.println("✅ [MYSQL] Cliente consultado: " + clienteConsultado.getNome());
    }

    @Test
    public void salvarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(88888888888L);
        Cliente clienteCadastrado = clienteDao.cadastrar(cliente);
        assertNotNull(clienteCadastrado);
        assertNotNull(clienteCadastrado.getId());

        System.out.println("✅ [MYSQL] Cliente cadastrado com ID: " + clienteCadastrado.getId());
    }

    @Test
    public void excluirCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(99999999999L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);

        clienteDao.excluir(cliente);
        clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNull(clienteConsultado);

        System.out.println("✅ [MYSQL] Cliente excluído com sucesso");
    }

    @Test
    public void alterarCliente() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente = criarCliente(10101010101L);
        clienteDao.cadastrar(cliente);

        Cliente clienteConsultado = clienteDao.consultar(cliente.getCpf());
        assertNotNull(clienteConsultado);

        clienteConsultado.setNome("Cliente Alterado MySQL");
        clienteConsultado.setEmail("alterado_mysql@test.com");
        clienteDao.alterar(clienteConsultado);

        Cliente clienteAlterado = clienteDao.consultar(clienteConsultado.getCpf());
        assertNotNull(clienteAlterado);
        assertEquals("Cliente Alterado MySQL", clienteAlterado.getNome());
        assertEquals("alterado_mysql@test.com", clienteAlterado.getEmail());

        System.out.println("✅ [MYSQL] Cliente alterado: " + clienteAlterado.getNome());
    }

    @Test
    public void buscarTodos() throws TipoChaveNaoEncontradaException, DAOException {
        Cliente cliente1 = criarCliente(20202020202L);
        clienteDao.cadastrar(cliente1);

        Cliente cliente2 = criarCliente(30303030303L);
        clienteDao.cadastrar(cliente2);

        Collection<Cliente> list = clienteDao.buscarTodos();
        assertTrue(list != null);
        assertTrue(list.size() >= 2);

        System.out.println("✅ [MYSQL] Total de clientes: " + list.size());
    }
}