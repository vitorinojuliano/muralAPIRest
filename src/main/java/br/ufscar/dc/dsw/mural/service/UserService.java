package br.ufscar.dc.dsw.mural.service;

import br.ufscar.dc.dsw.mural.models.User;
import br.ufscar.dc.dsw.mural.repositories.IUserDAO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {

    private final IUserDAO userDAO;
    private final PasswordEncoder passwordEncoder;

    public Optional<User> findByUsername(String username) {
        return userDAO.findByUsername(username);
    }

    public long count() {
        return userDAO.count();
    }

    public void save(String username, String password, String role) {
        log.info("Salvando usuário: {}", username);

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));
        user.setRole(role);

        userDAO.save(user);
        log.info("Usuário salvo com sucesso: {}", username);
    }
}