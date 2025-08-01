package liliyasavitska.gestioneeventi.controllers;

import jakarta.validation.Valid;
import liliyasavitska.gestioneeventi.entities.User;
import liliyasavitska.gestioneeventi.payloads.EventDTO;
import liliyasavitska.gestioneeventi.services.EventService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @GetMapping
    public List<EventDTO> getAll() {
        return eventService.getAllEvents();
    }

    @PostMapping
    public ResponseEntity<EventDTO> createEvent(@Valid @RequestBody EventDTO eventDTO, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(eventService.createEvent(eventDTO, user));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EventDTO> updateEvent(@PathVariable Long id, @Valid @RequestBody EventDTO eventDTO, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(eventService.updateEvent(id, eventDTO, user));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEvent(@PathVariable Long id, @AuthenticationPrincipal User user) {
        eventService.deleteEvent(id, user);
        return ResponseEntity.noContent().build();
    }
}
