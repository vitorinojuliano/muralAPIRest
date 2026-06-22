package br.ufscar.dc.dsw.mural.repositories;

import br.ufscar.dc.dsw.mural.models.Message;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import java.util.List;

public interface IMessageDAO extends CrudRepository<Message, Long> {
    List<Message> findAll();

    @Query("SELECT m FROM Message m ORDER BY m.id DESC")
    List<Message> findAllOrderedByIdDesc();

    List<Message> findByFromOrTo(String from, String to);
}