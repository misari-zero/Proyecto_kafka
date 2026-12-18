package pe.intevex.library.infraestructure.web.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;

public record CreateBookRequest(
        @NotBlank(message = "es obligatorio")
        @Pattern(regexp = "^978-\\d{10}$", message = "debe tener el formato 978-XXXXXXXXXX")
        String isbn,
        @NotBlank(message = "es obligatorio") String title,
        @NotBlank(message = "es obligatorio") String author,
        @Positive(message = "debe ser mayor que 0") int copies) {
}
