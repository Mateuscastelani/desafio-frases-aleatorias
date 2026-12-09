package br.com.castelani.screenfrases.dto;

import jakarta.validation.constraints.NotBlank;
import org.hibernate.validator.constraints.URL;

public record FraseDTO(
        Long id,
        @NotBlank(message = "Obrigatório")
        String titulo,
        @NotBlank(message = "Obrigatório")
        String frase,
        @NotBlank(message = "Obrigatório")
        String personagem,
        @NotBlank(message = "Obrigatório")
        @URL(message = "O poster deve ser uma URL válida")
        String poster) {
}
