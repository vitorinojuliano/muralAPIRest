package br.ufscar.dc.dsw.mural.controllers;

import br.ufscar.dc.dsw.mural.dto.MessageRequestDTO;
import br.ufscar.dc.dsw.mural.dto.MessageResponseDTO;
import br.ufscar.dc.dsw.mural.service.MessageService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/messages")
@RequiredArgsConstructor
@Slf4j
public class MessageController {

    private final MessageService messageService;

    @GetMapping
    public ResponseEntity<List<MessageResponseDTO>> getAllMessages() {
        log.info("GET /api/messages");
        return ResponseEntity.ok(messageService.getAllMessages());
    }

    @GetMapping("/{id}")
    public ResponseEntity<MessageResponseDTO> getMessageById(@PathVariable Long id) {
        log.info("GET /api/messages/{}", id);
        return ResponseEntity.ok(messageService.getMessageById(id));
    }

    @PostMapping
    public ResponseEntity<?> createMessage(
            @Valid @RequestBody MessageRequestDTO request,
            BindingResult bindingResult) {
        log.info("POST /api/messages - {}", request);

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        if (request.getFrom().trim().equals(request.getTo().trim())) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "De e Para não podem ser iguais");
            return ResponseEntity.badRequest().body(error);
        }

        MessageResponseDTO response = messageService.createMessage(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateMessage(
            @PathVariable Long id,
            @Valid @RequestBody MessageRequestDTO request,
            BindingResult bindingResult) {
        log.info("PUT /api/messages/{} - {}", id, request);

        if (bindingResult.hasErrors()) {
            Map<String, String> errors = new HashMap<>();
            for (FieldError error : bindingResult.getFieldErrors()) {
                errors.put(error.getField(), error.getDefaultMessage());
            }
            return ResponseEntity.badRequest().body(errors);
        }

        if (request.getFrom().trim().equals(request.getTo().trim())) {
            Map<String, String> error = new HashMap<>();
            error.put("error", "De e Para não podem ser iguais");
            return ResponseEntity.badRequest().body(error);
        }

        try {
            MessageResponseDTO response = messageService.updateMessage(id, request);
            return ResponseEntity.ok(response);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMessage(@PathVariable Long id) {
        log.info("DELETE /api/messages/{}", id);
        try {
            messageService.deleteMessage(id);
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/by-user")
    public ResponseEntity<List<MessageResponseDTO>> getMessagesByUser(
            @RequestParam String username) {
        log.info("GET /api/messages/by-user?username={}", username);
        return ResponseEntity.ok(messageService.getMessagesByUser(username));
    }
}