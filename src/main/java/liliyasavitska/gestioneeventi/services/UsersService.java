package liliyasavitska.gestioneeventi.services;


import liliyasavitska.gestioneeventi.entities.User;
import liliyasavitska.gestioneeventi.exceptions.BadRequestException;
import liliyasavitska.gestioneeventi.payloads.NewUserDTO;
import liliyasavitska.gestioneeventi.repositories.UsersRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UsersService implements UserDetailsService {

    @Autowired
    private UsersRepository usersRepository;
    @Autowired
    private PasswordEncoder bcrypt;


    //
    public User save(NewUserDTO payload) {

        this.usersRepository.findById(payload.username()).ifPresent(user -> {
            throw new BadRequestException("L'username " + user.getUsername() + " è già in uso!");
        });
        User newUser = new User(payload.username(), payload.email(), bcrypt.encode(payload.password()));

        User savedUser = this.usersRepository.save(newUser);
        log.info("L'utente con id: " + savedUser.getId() + " è stato salvato correttamente!");

        return savedUser;
    }

}
