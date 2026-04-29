package br.com.lucas.finances.dto;

import br.com.lucas.finances.model.Transaction;
import br.com.lucas.finances.model.TransactionType;

import java.math.BigDecimal;
import java.time.LocalDate;

// No Java 21, usamos "record" em vez de "class" para DTOs. É mais limpo e não precisa de Lombok!
public record TransactionResponseDTO(
        Long id,
        String description,
        BigDecimal amount,
        TransactionType type,
        LocalDate date,
        String categoryName // Repare que aqui vamos devolver só o NOME da categoria, e não o objeto inteiro!
) {
    // Esse construtor ensina o DTO a se montar sozinho a partir de uma Entity Transacao
    public TransactionResponseDTO(Transaction transaction) {
        this(
                transaction.getId(),
                transaction.getDescription(),
                transaction.getAmount(),
                transaction.getType(),
                transaction.getDate(),
                transaction.getCategory().getName()
        );
    }
}
