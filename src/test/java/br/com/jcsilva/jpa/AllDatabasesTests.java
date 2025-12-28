package br.com.jcsilva.jpa;

import br.com.jcsilva.jpa.mysql.ClienteJpaDAO_MySQLTest;
import br.com.jcsilva.jpa.mysql.ProdutoJpaDAO_MySQLTest;
import br.com.jcsilva.jpa.postgres1.ClienteJpaDAO_Postgres1Test;
import br.com.jcsilva.jpa.mongodb.AuditoriaDAOTest;
import br.com.jcsilva.jpa.mongodb.LogDAOTest;
import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        // PostgreSQL 2
        ClienteJpaDAOTest.class,
        ProdutoJpaDAOTest.class,
        VendaJpaDAOTest.class,

        // PostgreSQL 1
        ClienteJpaDAO_Postgres1Test.class,

        // MySQL
        ClienteJpaDAO_MySQLTest.class,
        ProdutoJpaDAO_MySQLTest.class,

        // MongoDB
        LogDAOTest.class,
        AuditoriaDAOTest.class
})
public class AllDatabasesTests {
}