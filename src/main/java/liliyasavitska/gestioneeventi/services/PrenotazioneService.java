package liliyasavitska.gestioneeventi.services;

import liliyasavitska.gestioneeventi.entities.Event;
import liliyasavitska.gestioneeventi.entities.Prenotazione;
import liliyasavitska.gestioneeventi.entities.User;
import liliyasavitska.gestioneeventi.payloads.PrenotazioneDTO;
import liliyasavitska.gestioneeventi.repositories.EventRepository;
import liliyasavitska.gestioneeventi.repositories.PrenotazioneRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PrenotazioneService {
    @Autowired
    EventRepository eventRepository;
    @Autowired
    PrenotazioneRepository prenotazioneRepository;

    public PrenotazioneDTO reserveSpot(Long eventId, User user) {
        Event event = eventRepository.findById(eventId).orElseThrow();
        if (event.getBooked() >= event.getPostiDisponibili()) {
            throw new RuntimeException("Posti esauriti");
        }

        event.setBooked(event.getBooked() + 1);
        eventRepository.save(event);

        Prenotazione pre = Prenotazione.builder()
                .user(user)
                .event(event)
                .build();
        return PrenotazioneDTO.fromEntity(prenotazioneRepository.save(pre));
    }

}
