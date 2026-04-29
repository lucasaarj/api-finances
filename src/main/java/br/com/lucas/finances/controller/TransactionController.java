package br.com.lucas.finances.controller;

import br.com.lucas.finances.dto.TransactionResponseDTO;
import br.com.lucas.finances.model.Transaction;
import br.com.lucas.finances.service.TransactionService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController {

    @Autowired
    private TransactionService service;

    @PostMapping
    public ResponseEntity<Transaction> create(@Valid @RequestBody Transaction transaction) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.create(transaction));
    }

    @GetMapping
    public List<TransactionResponseDTO> listAll() {
        return service.listAll();
    }

    @GetMapping("/balance")
    public ResponseEntity<java.math.BigDecimal> getBalance() {
        return ResponseEntity.ok(service.calculateBalance());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Transaction> update(@PathVariable Long id, @Valid @RequestBody Transaction updatedTransaction) {
        return service.update(id, updatedTransaction)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (service.delete(id)) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}
