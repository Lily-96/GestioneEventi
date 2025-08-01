package liliyasavitska.gestioneeventi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
public class Prenotazione {
    @Id
    @GeneratedValue
    Long id;
    @ManyToOne
    User user;
    @ManyToOne
    Event event;
    LocalDateTime timestamp = LocalDateTime.now();

    public Prenotazione(Event event, User user, Long id) {
        this.event = event;
        this.user = user;
        this.id = id;
    }


}
