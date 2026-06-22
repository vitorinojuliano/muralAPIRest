package br.ufscar.dc.dsw.mural.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageResponseDTO {
    private Long id;
    private String from;
    private String to;
    private String message;
    private LocalDateTime timestamp;
}