package liliyasavitska.gestioneeventi.repositories;

import liliyasavitska.gestioneeventi.entities.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}
