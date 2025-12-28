package br.com.jcsilva.dao.mongodb;

import br.com.jcsilva.domain.AuditoriaVenda;
import br.com.jcsilva.exceptions.DAOException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.mongodb.client.model.Filters.eq;

public class AuditoriaDAO implements IAuditoriaDAO {

    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "vendas_online_mongo";
    private static final String COLLECTION_NAME = "auditoria_vendas";

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public AuditoriaDAO() {
        try {
            this.mongoClient = MongoClients.create(CONNECTION_STRING);
            this.database = mongoClient.getDatabase(DATABASE_NAME);
            this.collection = database.getCollection(COLLECTION_NAME);
        } catch (Exception e) {
            System.err.println("Erro ao conectar no MongoDB: " + e.getMessage());
        }
    }

    @Override
    public void registrar(AuditoriaVenda auditoria) throws DAOException {
        try {
            Document doc = new Document()
                    .append("codigoVenda", auditoria.getCodigoVenda())
                    .append("statusAnterior", auditoria.getStatusAnterior())
                    .append("statusNovo", auditoria.getStatusNovo())
                    .append("valorTotal", auditoria.getValorTotal() != null ? auditoria.getValorTotal().doubleValue() : null)
                    .append("clienteCpf", auditoria.getClienteCpf())
                    .append("clienteNome", auditoria.getClienteNome())
                    .append("dataAlteracao", Date.from(auditoria.getDataAlteracao().atZone(ZoneId.systemDefault()).toInstant()))
                    .append("usuarioAlteracao", auditoria.getUsuarioAlteracao())
                    .append("motivoAlteracao", auditoria.getMotivoAlteracao());

            collection.insertOne(doc);
            auditoria.setId(doc.getObjectId("_id").toString());
        } catch (Exception e) {
            throw new DAOException("ERRO REGISTRANDO AUDITORIA NO MONGODB", e);
        }
    }

    @Override
    public List<AuditoriaVenda> buscarPorCodigoVenda(String codigoVenda) throws DAOException {
        try {
            List<AuditoriaVenda> auditorias = new ArrayList<>();
            collection.find(eq("codigoVenda", codigoVenda))
                    .forEach(doc -> auditorias.add(documentToAuditoria(doc)));
            return auditorias;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO AUDITORIAS POR CÓDIGO DE VENDA", e);
        }
    }

    @Override
    public List<AuditoriaVenda> buscarPorCliente(String cpf) throws DAOException {
        try {
            List<AuditoriaVenda> auditorias = new ArrayList<>();
            collection.find(eq("clienteCpf", cpf))
                    .forEach(doc -> auditorias.add(documentToAuditoria(doc)));
            return auditorias;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO AUDITORIAS POR CLIENTE", e);
        }
    }

    @Override
    public List<AuditoriaVenda> buscarTodas() throws DAOException {
        try {
            List<AuditoriaVenda> auditorias = new ArrayList<>();
            collection.find().forEach(doc -> auditorias.add(documentToAuditoria(doc)));
            return auditorias;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO TODAS AS AUDITORIAS", e);
        }
    }

    @Override
    public void limparAuditorias() throws DAOException {
        try {
            collection.deleteMany(new Document());
        } catch (Exception e) {
            throw new DAOException("ERRO LIMPANDO AUDITORIAS", e);
        }
    }

    private AuditoriaVenda documentToAuditoria(Document doc) {
        AuditoriaVenda auditoria = new AuditoriaVenda();
        auditoria.setId(doc.getObjectId("_id").toString());
        auditoria.setCodigoVenda(doc.getString("codigoVenda"));
        auditoria.setStatusAnterior(doc.getString("statusAnterior"));
        auditoria.setStatusNovo(doc.getString("statusNovo"));

        Double valorTotal = doc.getDouble("valorTotal");
        if (valorTotal != null) {
            auditoria.setValorTotal(BigDecimal.valueOf(valorTotal));
        }

        auditoria.setClienteCpf(doc.getString("clienteCpf"));
        auditoria.setClienteNome(doc.getString("clienteNome"));

        Date date = doc.getDate("dataAlteracao");
        if (date != null) {
            auditoria.setDataAlteracao(LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault()));
        }

        auditoria.setUsuarioAlteracao(doc.getString("usuarioAlteracao"));
        auditoria.setMotivoAlteracao(doc.getString("motivoAlteracao"));
        return auditoria;
    }

    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}