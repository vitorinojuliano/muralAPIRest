package br.ufscar.dc.dsw.mural.repositories;

import br.ufscar.dc.dsw.mural.models.User;
import org.springframework.data.repository.CrudRepository;

import java.util.Optional;

public interface IUserDAO extends CrudRepository<User, Long> {
    Optional<User> findByUsername(String username);
}