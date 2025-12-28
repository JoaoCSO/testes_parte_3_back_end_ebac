package br.com.jcsilva.jpa.mongodb;

import br.com.jcsilva.dao.mongodb.AuditoriaDAO;
import br.com.jcsilva.dao.mongodb.IAuditoriaDAO;
import br.com.jcsilva.domain.AuditoriaVenda;
import br.com.jcsilva.exceptions.DAOException;
import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.junit.Assert.*;

public class AuditoriaDAOTest {

    private IAuditoriaDAO auditoriaDAO;

    @Before
    public void init() {
        auditoriaDAO = new AuditoriaDAO();
    }

    // COMENTADO PARA VER OS DADOS NO MONGODB COMPASS
    // Descomente quando quiser limpar após os testes
    /*
    @After
    public void end() throws DAOException {
        auditoriaDAO.limparAuditorias();
    }
    */

    private AuditoriaVenda criarAuditoria(String codigoVenda, String statusAnterior, String statusNovo) {
        AuditoriaVenda auditoria = new AuditoriaVenda();
        auditoria.setCodigoVenda(codigoVenda);
        auditoria.setStatusAnterior(statusAnterior);
        auditoria.setStatusNovo(statusNovo);
        auditoria.setValorTotal(BigDecimal.valueOf(150.00));
        auditoria.setClienteCpf("12345678901");
        auditoria.setClienteNome("Cliente Teste");
        auditoria.setUsuarioAlteracao("admin");
        auditoria.setMotivoAlteracao("Teste de auditoria");
        return auditoria;
    }

    @Test
    public void registrarAuditoria() throws DAOException {
        AuditoriaVenda auditoria = criarAuditoria("VENDA001", "INICIADA", "CONCLUIDA");
        auditoriaDAO.registrar(auditoria);

        assertNotNull(auditoria.getId());
        System.out.println("✅ [MONGODB] Auditoria registrada com ID: " + auditoria.getId());
    }

    @Test
    public void buscarPorCodigoVenda() throws DAOException {
        AuditoriaVenda auditoria1 = criarAuditoria("VENDA002", "INICIADA", "CONCLUIDA");
        auditoriaDAO.registrar(auditoria1);

        AuditoriaVenda auditoria2 = criarAuditoria("VENDA002", "CONCLUIDA", "CANCELADA");
        auditoriaDAO.registrar(auditoria2);

        AuditoriaVenda auditoria3 = criarAuditoria("VENDA003", "INICIADA", "CONCLUIDA");
        auditoriaDAO.registrar(auditoria3);

        List<AuditoriaVenda> auditorias = auditoriaDAO.buscarPorCodigoVenda("VENDA002");
        assertNotNull(auditorias);
        assertEquals(2, auditorias.size());

        System.out.println("✅ [MONGODB] Auditorias da VENDA002 encontradas: " + auditorias.size());
    }

    @Test
    public void buscarPorCliente() throws DAOException {
        AuditoriaVenda auditoria1 = criarAuditoria("VENDA004", "INICIADA", "CONCLUIDA");
        auditoria1.setClienteCpf("11111111111");
        auditoriaDAO.registrar(auditoria1);

        AuditoriaVenda auditoria2 = criarAuditoria("VENDA005", "INICIADA", "CANCELADA");
        auditoria2.setClienteCpf("11111111111");
        auditoriaDAO.registrar(auditoria2);

        AuditoriaVenda auditoria3 = criarAuditoria("VENDA006", "INICIADA", "CONCLUIDA");
        auditoria3.setClienteCpf("22222222222");
        auditoriaDAO.registrar(auditoria3);

        List<AuditoriaVenda> auditorias = auditoriaDAO.buscarPorCliente("11111111111");
        assertNotNull(auditorias);
        assertEquals(2, auditorias.size());

        System.out.println("✅ [MONGODB] Auditorias do cliente 11111111111: " + auditorias.size());
    }

    @Test
    public void buscarTodas() throws DAOException {
        auditoriaDAO.registrar(criarAuditoria("VENDA007", "INICIADA", "CONCLUIDA"));
        auditoriaDAO.registrar(criarAuditoria("VENDA008", "INICIADA", "CANCELADA"));
        auditoriaDAO.registrar(criarAuditoria("VENDA009", "CONCLUIDA", "CANCELADA"));

        List<AuditoriaVenda> auditorias = auditoriaDAO.buscarTodas();
        assertNotNull(auditorias);
        assertTrue(auditorias.size() >= 3);

        System.out.println("✅ [MONGODB] Total de auditorias: " + auditorias.size());
        auditorias.forEach(aud -> System.out.println("   - " + aud));
    }

    @Test
    public void limparAuditorias() throws DAOException {
        auditoriaDAO.registrar(criarAuditoria("VENDA010", "INICIADA", "CONCLUIDA"));
        auditoriaDAO.registrar(criarAuditoria("VENDA011", "INICIADA", "CANCELADA"));

        List<AuditoriaVenda> auditoriasAntes = auditoriaDAO.buscarTodas();
        assertTrue(auditoriasAntes.size() >= 2);

        auditoriaDAO.limparAuditorias();

        List<AuditoriaVenda> auditoriasDepois = auditoriaDAO.buscarTodas();
        assertEquals(0, auditoriasDepois.size());

        System.out.println("✅ [MONGODB] Auditorias limpas com sucesso");
    }
}