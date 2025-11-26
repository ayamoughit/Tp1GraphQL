package ma.emsi.moughit.tp1graphql;

import ma.emsi.moughit.tp1graphql.bean.Centre;
import ma.emsi.moughit.tp1graphql.bean.Etudiant;
import ma.emsi.moughit.tp1graphql.bean.Genre;
import ma.emsi.moughit.tp1graphql.repository.CentreRepository;
import ma.emsi.moughit.tp1graphql.repository.EtudiantRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class Tp1GraphQlApplicationTests {

    @Autowired
    private CentreRepository centreRepository;

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Test
    void contextLoads() {
        // Application context loads successfully
        assertNotNull(centreRepository);
        assertNotNull(etudiantRepository);
    }

    @Test
    void testInitializesCentresWithCorrectData() {
        // Test that 2 centres are initialized with correct data
        long centreCount = centreRepository.count();
        assertTrue(centreCount >= 2, "Should have at least 2 centres");

        Centre centre1 = centreRepository.findAll().stream()
                .filter(c -> "Maarif".equals(c.getNom()))
                .findFirst()
                .orElse(null);

        assertNotNull(centre1, "Centre 'Maarif' should be initialized");
        assertEquals("Maarif", centre1.getNom());
        assertEquals("Biranzarane", centre1.getAdresse());

        Centre centre2 = centreRepository.findAll().stream()
                .filter(c -> "Oranges".equals(c.getNom()))
                .findFirst()
                .orElse(null);

        assertNotNull(centre2, "Centre 'Oranges' should be initialized");
        assertEquals("Oranges", centre2.getNom());
        assertEquals("Oulfa", centre2.getAdresse());
    }

    @Test
    void testInitializesStudentsWithCorrectData() {
        // Test that 4 students are initialized with correct data
        long studentCount = etudiantRepository.count();
        assertTrue(studentCount >= 4, "Should have at least 4 students");

        Etudiant et1 = etudiantRepository.findAll().stream()
                .filter(e -> "Adnani".equals(e.getNom()) && "Brahim".equals(e.getPrenom()))
                .findFirst()
                .orElse(null);

        assertNotNull(et1, "Student 'Adnani Brahim' should be initialized");
        assertEquals("Adnani", et1.getNom());
        assertEquals("Brahim", et1.getPrenom());
        assertEquals(Genre.Homme, et1.getGenre());

        Etudiant et2 = etudiantRepository.findAll().stream()
                .filter(e -> "Alami".equals(e.getNom()) && "Ilham".equals(e.getPrenom()))
                .findFirst()
                .orElse(null);

        assertNotNull(et2, "Student 'Alami Ilham' should be initialized");
        assertEquals("Alami", et2.getNom());
        assertEquals("Ilham", et2.getPrenom());
        assertEquals(Genre.Femme, et2.getGenre());

        Etudiant et3 = etudiantRepository.findAll().stream()
                .filter(e -> "Fadli".equals(e.getNom()) && "Moad".equals(e.getPrenom()))
                .findFirst()
                .orElse(null);

        assertNotNull(et3, "Student 'Fadli Moad' should be initialized");
        assertEquals("Fadli", et3.getNom());
        assertEquals("Moad", et3.getPrenom());
        assertEquals(Genre.Homme, et3.getGenre());

        Etudiant et4 = etudiantRepository.findAll().stream()
                .filter(e -> "Hamdani".equals(e.getNom()) && "Adil".equals(e.getPrenom()))
                .findFirst()
                .orElse(null);

        assertNotNull(et4, "Student 'Hamdani Adil' should be initialized");
        assertEquals("Hamdani", et4.getNom());
        assertEquals("Adil", et4.getPrenom());
        assertEquals(Genre.Homme, et4.getGenre());
    }

    @Test
    void testStudentsLinkedToCorrectCentres() {
        // Test that students are linked to correct centres
        Centre centre1 = centreRepository.findAll().stream()
                .filter(c -> "Maarif".equals(c.getNom()))
                .findFirst()
                .orElse(null);

        Centre centre2 = centreRepository.findAll().stream()
                .filter(c -> "Oranges".equals(c.getNom()))
                .findFirst()
                .orElse(null);

        assertNotNull(centre1, "Centre 'Maarif' should exist");
        assertNotNull(centre2, "Centre 'Oranges' should exist");

        Etudiant et1 = etudiantRepository.findAll().stream()
                .filter(e -> "Adnani".equals(e.getNom()))
                .findFirst()
                .orElse(null);

        Etudiant et2 = etudiantRepository.findAll().stream()
                .filter(e -> "Alami".equals(e.getNom()))
                .findFirst()
                .orElse(null);

        Etudiant et3 = etudiantRepository.findAll().stream()
                .filter(e -> "Fadli".equals(e.getNom()))
                .findFirst()
                .orElse(null);

        Etudiant et4 = etudiantRepository.findAll().stream()
                .filter(e -> "Hamdani".equals(e.getNom()))
                .findFirst()
                .orElse(null);

        assertNotNull(et1);
        assertNotNull(et2);
        assertNotNull(et3);
        assertNotNull(et4);

        // First two students should be in Maarif centre
        assertEquals(centre1.getId(), et1.getCentre().getId());
        assertEquals(centre1.getId(), et2.getCentre().getId());

        // Last two students should be in Oranges centre
        assertEquals(centre2.getId(), et3.getCentre().getId());
        assertEquals(centre2.getId(), et4.getCentre().getId());
    }

    @Test
    void testAllEntitiesPersistedInDatabase() {
        // Test that all entities are actually persisted in the database
        long centreCount = centreRepository.count();
        long studentCount = etudiantRepository.count();

        assertTrue(centreCount >= 2, "At least 2 centres should be persisted");
        assertTrue(studentCount >= 4, "At least 4 students should be persisted");

        // Verify we can retrieve them
        assertTrue(centreRepository.findAll().size() >= 2);
        assertTrue(etudiantRepository.findAll().size() >= 4);
    }

    @Test
    void testMainMethodExecutionWithoutExceptions() {
        // Test that application starts and main method executes without exceptions
        // This test verifies that the application context loaded successfully
        // and the run() method executed during startup
        assertNotNull(centreRepository);
        assertNotNull(etudiantRepository);

        // Verify data was initialized
        assertTrue(centreRepository.count() >= 2, "Data should be initialized during startup");
        assertTrue(etudiantRepository.count() >= 4, "Data should be initialized during startup");
    }

}
