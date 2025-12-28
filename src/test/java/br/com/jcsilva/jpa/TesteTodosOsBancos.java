package br.com.jcsilva.jpa;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.sql.Connection;
import java.sql.DriverManager;

public class TesteTodosOsBancos {

    public static void main(String[] args) {
        System.out.println("========================================");
        System.out.println("  TESTE DE CONEXÃO - TODOS OS BANCOS");
        System.out.println("========================================\n");

        // 1. PostgreSQL - vendas_online_2
        testarPostgres2();

        // 2. PostgreSQL - vendas_online
        testarPostgres1();

        // 3. MySQL
        testarMySQL();

        // 4. MongoDB
        testarMongoDB();

        System.out.println("\n========================================");
        System.out.println("  TESTE CONCLUÍDO!");
        System.out.println("========================================");
    }

    private static void testarPostgres2() {
        System.out.println("1. Testando PostgreSQL - vendas_online_2...");
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory("vendas-online-postgres2");
            em = emf.createEntityManager();
            System.out.println("   ✅ PostgreSQL 2 (vendas_online_2) - CONECTADO!\n");
        } catch (Exception e) {
            System.err.println("   ❌ PostgreSQL 2 - ERRO: " + e.getMessage() + "\n");
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    private static void testarPostgres1() {
        System.out.println("2. Testando PostgreSQL - vendas_online...");
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory("vendas-online-postgres1");
            em = emf.createEntityManager();
            System.out.println("   ✅ PostgreSQL 1 (vendas_online) - CONECTADO!\n");
        } catch (Exception e) {
            System.err.println("   ❌ PostgreSQL 1 - ERRO: " + e.getMessage() + "\n");
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    private static void testarMySQL() {
        System.out.println("3. Testando MySQL...");
        EntityManagerFactory emf = null;
        EntityManager em = null;
        try {
            emf = Persistence.createEntityManagerFactory("vendas-online-mysql");
            em = emf.createEntityManager();
            System.out.println("   ✅ MySQL (vendas_online_mysql) - CONECTADO!\n");
        } catch (Exception e) {
            System.err.println("   ❌ MySQL - ERRO: " + e.getMessage() + "\n");
        } finally {
            if (em != null) em.close();
            if (emf != null) emf.close();
        }
    }

    private static void testarMongoDB() {
        System.out.println("4. Testando MongoDB...");
        MongoClient mongoClient = null;
        try {
            mongoClient = MongoClients.create("mongodb://localhost:27017");
            mongoClient.getDatabase("vendas_online_mongo").getName();
            System.out.println("   ✅ MongoDB (vendas_online_mongo) - CONECTADO!\n");
        } catch (Exception e) {
            System.err.println("   ❌ MongoDB - ERRO: " + e.getMessage() + "\n");
        } finally {
            if (mongoClient != null) mongoClient.close();
        }
    }
}