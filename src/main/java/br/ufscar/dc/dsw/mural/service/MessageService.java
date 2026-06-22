package br.ufscar.dc.dsw.mural.service;

import br.ufscar.dc.dsw.mural.dto.MessageRequestDTO;
import br.ufscar.dc.dsw.mural.dto.MessageResponseDTO;
import br.ufscar.dc.dsw.mural.models.Message;
import br.ufscar.dc.dsw.mural.repositories.IMessageDAO;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
public class MessageService {

    private final IMessageDAO messageDAO;

    public List<MessageResponseDTO> getAllMessages() {
        log.info("Buscando todas as mensagens");
        return messageDAO.findAllOrderedByIdDesc()
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    public MessageResponseDTO getMessageById(Long id) {
        log.info("Buscando mensagem por ID: {}", id);
        Message message = messageDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensagem não encontrada"));
        return convertToResponseDTO(message);
    }

    public MessageResponseDTO createMessage(MessageRequestDTO request) {
        log.info("Criando nova mensagem: {}", request);

        Message message = new Message();
        message.setFrom(request.getFrom());
        message.setTo(request.getTo());
        message.setMessage(request.getMessage());
        message.setTimestamp(LocalDateTime.now());

        Message saved = messageDAO.save(message);
        log.info("Mensagem criada com sucesso: ID {}", saved.getId());
        return convertToResponseDTO(saved);
    }

    public MessageResponseDTO updateMessage(Long id, MessageRequestDTO request) {
        log.info("Atualizando mensagem ID: {}", id);

        Message existing = messageDAO.findById(id)
                .orElseThrow(() -> new RuntimeException("Mensagem não encontrada"));

        existing.setFrom(request.getFrom());
        existing.setTo(request.getTo());
        existing.setMessage(request.getMessage());

        Message updated = messageDAO.save(existing);
        log.info("Mensagem atualizada com sucesso: ID {}", updated.getId());
        return convertToResponseDTO(updated);
    }

    public void deleteMessage(Long id) {
        log.info("Deletando mensagem ID: {}", id);
        if (!messageDAO.existsById(id)) {
            throw new RuntimeException("Mensagem não encontrada");
        }
        messageDAO.deleteById(id);
        log.info("Mensagem deletada com sucesso: ID {}", id);
    }

    public List<MessageResponseDTO> getMessagesByUser(String username) {
        log.info("Buscando mensagens do usuário: {}", username);
        return messageDAO.findByFromOrTo(username, username)
                .stream()
                .map(this::convertToResponseDTO)
                .collect(Collectors.toList());
    }

    private MessageResponseDTO convertToResponseDTO(Message message) {
        return new MessageResponseDTO(
                message.getId(),
                message.getFrom(),
                message.getTo(),
                message.getMessage(),
                message.getTimestamp()
        );
    }
}