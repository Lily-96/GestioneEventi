package liliyasavitska.gestioneeventi.services;

import liliyasavitska.gestioneeventi.entities.User;
import liliyasavitska.gestioneeventi.exceptions.UnauthorizedException;
import liliyasavitska.gestioneeventi.payloads.LoginDTO;
import liliyasavitska.gestioneeventi.tools.JWTTools;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    @Autowired
    private UsersService usersService;

    @Autowired
    private JWTTools jwtTools;

    @Autowired
    private PasswordEncoder bcrypt;

    public String checkCredentialsAndGenerateToken(LoginDTO body) {
        User found = this.usersService.findByEmail(body.email());

        if (bcrypt.matches(body.password(), found.getPassword())) {

            String accessToken = jwtTools.createToken(found);

            return accessToken;
        } else {

            throw new UnauthorizedException("Credenziali errate!");
        }
    }
}
