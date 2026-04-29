package br.com.lucas.finances.service;

import br.com.lucas.finances.dto.TransactionResponseDTO;
import br.com.lucas.finances.model.Transaction;
import br.com.lucas.finances.repository.TransactionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

@Service
public class TransactionService {

    @Autowired
    private TransactionRepository repository;

    public BigDecimal calculateBalance() {
        BigDecimal incomes = repository.sumAmountByType(br.com.lucas.finances.model.TransactionType.INCOME);
        BigDecimal expenses = repository.sumAmountByType(br.com.lucas.finances.model.TransactionType.EXPENSE);

        // If there are no records, the database returns null. We guarantee that it will become zero:
        if (incomes == null) incomes = BigDecimal.ZERO;
        if (expenses == null) expenses = BigDecimal.ZERO;

        return incomes.subtract(expenses);
    }

    public Transaction create(Transaction transaction) {
        return repository.save(transaction);
    }

    public List<TransactionResponseDTO> listAll(){
        return repository.findAll().stream()
                .map(TransactionResponseDTO::new)
                .toList();
    }

    public Optional<Transaction> update(Long id, Transaction updatedTransaction) {
            return repository.findById(id).map(transaction -> {
                transaction.setDescription(updatedTransaction.getDescription());
                transaction.setAmount(updatedTransaction.getAmount());
                transaction.setType(updatedTransaction.getType());
                transaction.setDate(updatedTransaction.getDate());
                transaction.setCategory(updatedTransaction.getCategory());
                return repository.save(transaction);
            });
    }

    public boolean delete (Long id) {
        if (repository.existsById(id)) {
            repository.deleteById(id);
            return true;
        }
        return false;
    }
}
