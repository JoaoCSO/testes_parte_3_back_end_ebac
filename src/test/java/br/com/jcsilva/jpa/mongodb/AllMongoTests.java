package br.com.jcsilva.jpa.mongodb;

import org.junit.runner.RunWith;
import org.junit.runners.Suite;

@RunWith(Suite.class)
@Suite.SuiteClasses({
        LogDAOTest.class,
        AuditoriaDAOTest.class
})
public class AllMongoTests {
}