package dio.budgeting.application;

import dio.budgeting.application.input.PersistTransactionInput;
import dio.budgeting.domain.Category;
import dio.budgeting.domain.Transaction;
import dio.budgeting.domain.TransactionRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

class PersistTransactionUseCaseTest {
    private final TransactionRepository repository = mock(TransactionRepository.class);
    private final PersistTransactionUseCase useCase = new PersistTransactionUseCase(repository);

    static Stream<Arguments> invalidInputs() {
        return Stream.of(
                Arguments.of((PersistTransactionInput) null),
                Arguments.of(new PersistTransactionInput(null, 100, Category.AUTO)),
                Arguments.of(new PersistTransactionInput("  ", 100, Category.AUTO)),
                Arguments.of(new PersistTransactionInput("Gasolina", 0, Category.AUTO)),
                Arguments.of(new PersistTransactionInput("Gasolina", -1, Category.AUTO)),
                Arguments.of(new PersistTransactionInput("Gasolina", 100, null)));
    }

    @ParameterizedTest
    @MethodSource("invalidInputs")
    void rejectsInvalidInputBeforeSaving(PersistTransactionInput input) {
        assertThrows(IllegalArgumentException.class, () -> useCase.execute(input));
        verifyNoInteractions(repository);
    }

    @Test
    void savesValidTransactionWithTrimmedDescription() {
        when(repository.save(any(Transaction.class))).thenAnswer(call -> call.getArgument(0));
        var result = useCase.execute(new PersistTransactionInput(" Gasolina ", 100, Category.AUTO));
        assertNotNull(result);
        verify(repository).save(argThat(transaction -> "Gasolina".equals(transaction.getDescription())
                && transaction.getAmount() == 100 && transaction.getCategory() == Category.AUTO));
    }
}
