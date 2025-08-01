package liliyasavitska.gestioneeventi.services;

import liliyasavitska.gestioneeventi.entities.Event;
import liliyasavitska.gestioneeventi.entities.User;
import liliyasavitska.gestioneeventi.payloads.EventDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;

import java.util.stream.Collectors;

public class EventService {
    @Autowired
    Page<Event> eventRepository;

    public Page<EventDTO> getAllEvents() {
        return eventRepository.findAll()
                .stream()
                .map(EventDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public EventDTO createEvent(EventDTO dto, User organizer) {
        Event event = dto.toEntity();
        event.setOrganizer(organizer);
        event.setBooked(0);
        return EventDTO.fromEntity(eventRepository.save(event));
    }

    public EventDTO updateEvent(Long id, EventDTO dto, User user) {
        Event event = eventRepository.findById(id).orElseThrow();
        if (!event.getOrganizer().getId().equals(user.getId())) throw new RuntimeException("Non autorizzato");
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setLocation(dto.getLocation());
        event.setDate(dto.getDate());
        event.setCapacity(dto.getCapacity());
        return EventDTO.fromEntity(eventRepository.save(event));
    }

    public void deleteEvent(Long id, User user) {
        Event event = eventRepository.findById(id).orElseThrow();
        if (!event.getOrganizer().getId().equals(user.getId())) throw new RuntimeException("Non autorizzato");
        eventRepository.delete(event);
    }
}
