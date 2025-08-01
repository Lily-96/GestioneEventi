package liliyasavitska.gestioneeventi.payloads;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import liliyasavitska.gestioneeventi.entities.Event;
import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EventDTO {
    private Long id;

    @NotBlank(message = "Il titolo è obbligatorio")
    private String title;

    @NotBlank(message = "La descrizione è obbligatoria")
    private String description;

    @NotBlank(message = "Il luogo è obbligatorio")
    private String location;

    @Future(message = "La data deve essere nel futuro")
    private LocalDateTime date;

    @Min(value = 1, message = "La capienza deve essere almeno 1")
    private int postiDisponibili;



    public static EventDTO fromEntity(Event event) {
        return EventDTO.builder()
                .id(event.getId())
                .title(event.getTitle())
                .description(event.getDescription())
                .location(event.getLocation())
                .date(event.getDate())
                .postiDisponibili(event.getPostiDisponibili())
                .booked(event.getBooked())
                .organizerUsername(event.getOrganizer().getUsername())
                .build();
    }

    public Event toEntity() {
        return Event.builder()
                .title(this.title)
                .description(this.description)
                .location(this.location)
                .date(this.date)
                .postiDisponibili(this.postiDisponibili)
                .build();
}
