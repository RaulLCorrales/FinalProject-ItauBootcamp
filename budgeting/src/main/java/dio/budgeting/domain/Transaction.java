package dio.budgeting.domain;

import lombok.Getter;

@Getter
public class Transaction {
    private final TransactionId id;
    private final String description;
    private final long amount;
    private final Category category;

    public Transaction(String description, long amount, Category category) {
        this(new TransactionId(), description, amount, category);
    }

    public Transaction(TransactionId id, String description, long amount, Category category) {
        if (id == null) {
            throw new IllegalArgumentException("Identificador obrigatório");
        }
        if (description == null || description.isBlank()) {
            throw new IllegalArgumentException("Descrição obrigatória");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Valor deve ser maior que zero");
        }
        if (category == null) {
            throw new IllegalArgumentException("Categoria obrigatória");
        }
        this.id = id;
        this.description = description.trim();
        this.amount = amount;
        this.category = category;
    }
}
