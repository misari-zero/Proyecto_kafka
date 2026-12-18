package pe.intevex.library.infraestructure.web.dto;

import jakarta.validation.constraints.NotBlank;

public record CreateLoanRequest(
        @NotBlank(message = "es obligatorio") String memberId,
        @NotBlank(message = "es obligatorio") String isbn) {
}
