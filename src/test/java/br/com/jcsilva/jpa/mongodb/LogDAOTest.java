package br.com.jcsilva.jpa.mongodb;

import br.com.jcsilva.dao.mongodb.ILogDAO;
import br.com.jcsilva.dao.mongodb.LogDAO;
import br.com.jcsilva.domain.LogOperacao;
import br.com.jcsilva.exceptions.DAOException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.time.LocalDateTime;
import java.util.List;

import static org.junit.Assert.*;

public class LogDAOTest {

    private ILogDAO logDAO;

    @Before
    public void init() {
        logDAO = new LogDAO();
    }

    // COMENTADO PARA VER OS DADOS NO MONGODB COMPASS
    // Descomente quando quiser limpar após os testes
    /*
    @After
    public void end() throws DAOException {
        logDAO.limparLogs();
    }
    */

    private LogOperacao criarLog(String operacao, String entidade, String banco) {
        LogOperacao log = new LogOperacao();
        log.setOperacao(operacao);
        log.setEntidade(entidade);
        log.setChave("TESTE_" + System.currentTimeMillis());
        log.setUsuario("teste_usuario");
        log.setBanco(banco);
        log.setDetalhes("Teste de log no MongoDB");
        log.setSucesso(true);
        return log;
    }

    @Test
    public void registrarLog() throws DAOException {
        LogOperacao log = criarLog("INSERT", "Cliente", "postgres2");
        logDAO.registrar(log);

        assertNotNull(log.getId());
        System.out.println("✅ [MONGODB] Log registrado com ID: " + log.getId());
    }

    @Test
    public void buscarPorEntidade() throws DAOException {
        LogOperacao log1 = criarLog("INSERT", "Cliente", "postgres2");
        logDAO.registrar(log1);

        LogOperacao log2 = criarLog("UPDATE", "Cliente", "mysql");
        logDAO.registrar(log2);

        LogOperacao log3 = criarLog("INSERT", "Produto", "postgres1");
        logDAO.registrar(log3);

        List<LogOperacao> logs = logDAO.buscarPorEntidade("Cliente");
        assertNotNull(logs);
        assertTrue(logs.size() >= 2);

        System.out.println("✅ [MONGODB] Logs de Cliente encontrados: " + logs.size());
    }

    @Test
    public void buscarPorBanco() throws DAOException {
        LogOperacao log1 = criarLog("INSERT", "Cliente", "postgres2");
        logDAO.registrar(log1);

        LogOperacao log2 = criarLog("DELETE", "Produto", "postgres2");
        logDAO.registrar(log2);

        LogOperacao log3 = criarLog("UPDATE", "Venda", "mysql");
        logDAO.registrar(log3);

        List<LogOperacao> logs = logDAO.buscarPorBanco("postgres2");
        assertNotNull(logs);
        assertTrue(logs.size() >= 2);

        System.out.println("✅ [MONGODB] Logs do postgres2 encontrados: " + logs.size());
    }

    @Test
    public void buscarPorPeriodo() throws DAOException {
        LocalDateTime inicio = LocalDateTime.now().minusHours(1);
        LocalDateTime fim = LocalDateTime.now().plusHours(1);

        LogOperacao log1 = criarLog("INSERT", "Cliente", "postgres2");
        logDAO.registrar(log1);

        LogOperacao log2 = criarLog("UPDATE", "Produto", "mysql");
        logDAO.registrar(log2);

        List<LogOperacao> logs = logDAO.buscarPorPeriodo(inicio, fim);
        assertNotNull(logs);
        assertTrue(logs.size() >= 2);

        System.out.println("✅ [MONGODB] Logs no período encontrados: " + logs.size());
    }

    @Test
    public void buscarTodos() throws DAOException {
        logDAO.registrar(criarLog("INSERT", "Cliente", "postgres2"));
        logDAO.registrar(criarLog("UPDATE", "Produto", "mysql"));
        logDAO.registrar(criarLog("DELETE", "Venda", "postgres1"));

        List<LogOperacao> logs = logDAO.buscarTodos();
        assertNotNull(logs);
        assertTrue(logs.size() >= 3);

        System.out.println("✅ [MONGODB] Total de logs: " + logs.size());
        logs.forEach(log -> System.out.println("   - " + log));
    }

    @Test
    public void limparLogs() throws DAOException {
        logDAO.registrar(criarLog("INSERT", "Cliente", "postgres2"));
        logDAO.registrar(criarLog("UPDATE", "Produto", "mysql"));

        List<LogOperacao> logsAntes = logDAO.buscarTodos();
        assertTrue(logsAntes.size() >= 2);

        logDAO.limparLogs();

        List<LogOperacao> logsDepois = logDAO.buscarTodos();
        assertEquals(0, logsDepois.size());

        System.out.println("✅ [MONGODB] Logs limpos com sucesso");
    }
}