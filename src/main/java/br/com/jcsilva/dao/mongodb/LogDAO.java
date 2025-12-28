package br.com.jcsilva.dao.mongodb;

import br.com.jcsilva.domain.LogOperacao;
import br.com.jcsilva.exceptions.DAOException;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import static com.mongodb.client.model.Filters.*;

public class LogDAO implements ILogDAO {

    private static final String CONNECTION_STRING = "mongodb://localhost:27017";
    private static final String DATABASE_NAME = "vendas_online_mongo";
    private static final String COLLECTION_NAME = "logs_operacao";

    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> collection;

    public LogDAO() {
        try {
            this.mongoClient = MongoClients.create(CONNECTION_STRING);
            this.database = mongoClient.getDatabase(DATABASE_NAME);
            this.collection = database.getCollection(COLLECTION_NAME);
        } catch (Exception e) {
            System.err.println("Erro ao conectar no MongoDB: " + e.getMessage());
        }
    }

    @Override
    public void registrar(LogOperacao log) throws DAOException {
        try {
            Document doc = new Document()
                    .append("operacao", log.getOperacao())
                    .append("entidade", log.getEntidade())
                    .append("chave", log.getChave())
                    .append("usuario", log.getUsuario())
                    .append("dataHora", Date.from(log.getDataHora().atZone(ZoneId.systemDefault()).toInstant()))
                    .append("banco", log.getBanco())
                    .append("detalhes", log.getDetalhes())
                    .append("sucesso", log.isSucesso());

            collection.insertOne(doc);
            log.setId(doc.getObjectId("_id").toString());
        } catch (Exception e) {
            throw new DAOException("ERRO REGISTRANDO LOG NO MONGODB", e);
        }
    }

    @Override
    public List<LogOperacao> buscarPorEntidade(String entidade) throws DAOException {
        try {
            List<LogOperacao> logs = new ArrayList<>();
            collection.find(eq("entidade", entidade))
                    .forEach(doc -> logs.add(documentToLog(doc)));
            return logs;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO LOGS POR ENTIDADE", e);
        }
    }

    @Override
    public List<LogOperacao> buscarPorPeriodo(LocalDateTime inicio, LocalDateTime fim) throws DAOException {
        try {
            List<LogOperacao> logs = new ArrayList<>();
            Date dataInicio = Date.from(inicio.atZone(ZoneId.systemDefault()).toInstant());
            Date dataFim = Date.from(fim.atZone(ZoneId.systemDefault()).toInstant());

            collection.find(and(gte("dataHora", dataInicio), lte("dataHora", dataFim)))
                    .forEach(doc -> logs.add(documentToLog(doc)));
            return logs;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO LOGS POR PERÍODO", e);
        }
    }

    @Override
    public List<LogOperacao> buscarPorBanco(String banco) throws DAOException {
        try {
            List<LogOperacao> logs = new ArrayList<>();
            collection.find(eq("banco", banco))
                    .forEach(doc -> logs.add(documentToLog(doc)));
            return logs;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO LOGS POR BANCO", e);
        }
    }

    @Override
    public List<LogOperacao> buscarTodos() throws DAOException {
        try {
            List<LogOperacao> logs = new ArrayList<>();
            collection.find().forEach(doc -> logs.add(documentToLog(doc)));
            return logs;
        } catch (Exception e) {
            throw new DAOException("ERRO BUSCANDO TODOS OS LOGS", e);
        }
    }

    @Override
    public void limparLogs() throws DAOException {
        try {
            collection.deleteMany(new Document());
        } catch (Exception e) {
            throw new DAOException("ERRO LIMPANDO LOGS", e);
        }
    }

    private LogOperacao documentToLog(Document doc) {
        LogOperacao log = new LogOperacao();
        log.setId(doc.getObjectId("_id").toString());
        log.setOperacao(doc.getString("operacao"));
        log.setEntidade(doc.getString("entidade"));
        log.setChave(doc.getString("chave"));
        log.setUsuario(doc.getString("usuario"));

        Date date = doc.getDate("dataHora");
        if (date != null) {
            log.setDataHora(LocalDateTime.ofInstant(date.toInstant(), ZoneId.systemDefault()));
        }

        log.setBanco(doc.getString("banco"));
        log.setDetalhes(doc.getString("detalhes"));
        log.setSucesso(doc.getBoolean("sucesso", true));
        return log;
    }

    public void close() {
        if (mongoClient != null) {
            mongoClient.close();
        }
    }
}