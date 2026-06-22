package br.ufscar.dc.dsw.mural.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MessageRequestDTO {
    @NotBlank(message = "O campo 'De' é obrigatório")
    private String from;

    @NotBlank(message = "O campo 'Para' é obrigatório")
    private String to;

    @NotBlank(message = "O campo 'Mensagem' é obrigatório")
    private String message;
}