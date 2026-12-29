package dio.budgeting.infrastructure.persistence.http.request;

import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TransactionRequest(
        @NotBlank(message = "Descrição obrigatória") String description,
        @NotNull(message = "Categoria obrigatória") Category category,
        @Positive(message = "Valor deve ser maior que zero") long amount) {
    public PersistTransactionInput toInput() {
        return new PersistTransactionInput(description(), amount(), category());
    }
}
