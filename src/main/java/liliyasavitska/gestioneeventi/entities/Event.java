package liliyasavitska.gestioneeventi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@NoArgsConstructor

@Builder
public class Event {
    @Id
    @GeneratedValue
    Long id;
    String title, description, location;
    LocalDateTime date;
    int postiDisponibili;
    @ManyToOne
    User organizer;
    int booked;

    public Event(Long id, String title, String description, String location, LocalDateTime date, int postiDisponibili, User organizer, int booked) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.location = location;
        this.date = date;
        this.postiDisponibili = postiDisponibili;
        this.organizer = organizer;
        this.booked = booked;
    }


}
