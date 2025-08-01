package liliyasavitska.gestioneeventi.controllers;

import liliyasavitska.gestioneeventi.entities.User;
import liliyasavitska.gestioneeventi.payloads.PrenotazioneDTO;
import liliyasavitska.gestioneeventi.services.PrenotazioneService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class PrenotazioneController {
    @Autowired
    PrenotazioneService prenotazioneService;

    @PostMapping("/{eventId}")
    public ResponseEntity<PrenotazioneDTO> reserve(@PathVariable Long eventId, @AuthenticationPrincipal User user) {
        return ResponseEntity.ok(prenotazioneService.reserveSpot(eventId, user));
    }
}
