package ma.enset.filiere_service.repository;


import ma.enset.filiere_service.entities.Filiere;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FiliereRepository extends JpaRepository<Filiere, Long> {
}
