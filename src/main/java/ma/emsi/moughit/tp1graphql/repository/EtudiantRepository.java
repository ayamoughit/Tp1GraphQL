package ma.emsi.moughit.tp1graphql.repository;

import ma.emsi.moughit.tp1graphql.bean.Etudiant;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EtudiantRepository extends JpaRepository<Etudiant, Long> {
}
