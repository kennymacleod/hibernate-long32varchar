package reproduce;

import org.junit.Before;
import org.junit.ClassRule;
import org.junit.Test;
import org.testcontainers.containers.PostgreSQLContainer;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import static org.assertj.core.api.Assertions.assertThat;

public class MyEntityTest {
    private EntityManagerFactory emf;

    @ClassRule
    public static PostgreSQLContainer postgreSQLContainer = new PostgreSQLContainer<>("postgres:17")
            .withDatabaseName("recipes")
            .withUsername("postgres")
            .withPassword("postgres");

    @Before
    public void init() {
        System.setProperty("db.port", postgreSQLContainer.getFirstMappedPort().toString());
        emf = Persistence.createEntityManagerFactory("my-persistence-unit");

        var entity = new MyEntity();
        entity.setLongStr("foo");
        entity.setLong32Str("foo");
        entity.setClob("foo");

        var em = emf.createEntityManager();

        em.getTransaction().begin();
        em.persist(entity);
        em.getTransaction().commit();
    }

    @Test
    public void length_longvarchar() {
        var result = emf.createEntityManager().createQuery("select length(longStr) from MyEntity", Integer.class).getSingleResult();
        assertThat(result).isEqualTo(3);
    }

    @Test
    public void length_long32varchar() {
        var result = emf.createEntityManager().createQuery("select length(long32Str) from MyEntity", Integer.class).getSingleResult();
        assertThat(result).isEqualTo(3);
    }

    @Test
    public void length_clob() {
        var result = emf.createEntityManager().createQuery("select length(clob) from MyEntity", Integer.class).getSingleResult();
        assertThat(result).isEqualTo(3);
    }

    @Test
    public void like_longvarchar() {
        var result = emf.createEntityManager().createQuery("from MyEntity where longStr like '%oo'", MyEntity.class).getSingleResult();
        assertThat(result).isNotNull();
    }

    @Test
    public void like_long32varchar() {
        var result = emf.createEntityManager().createQuery("from MyEntity where long32Str like '%oo'", MyEntity.class).getSingleResult();
        assertThat(result).isNotNull();
    }
}
