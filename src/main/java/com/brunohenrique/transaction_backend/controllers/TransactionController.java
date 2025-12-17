package com.brunohenrique.transaction_backend.controllers;

import com.brunohenrique.transaction_backend.models.Transaction;
import com.brunohenrique.transaction_backend.repositories.TransactionRepository;
import com.brunohenrique.transaction_backend.services.TransactionService;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/transactions")
@CrossOrigin(origins = "*")
public class TransactionController {

    private final TransactionService service;

    public TransactionController(TransactionService service) {
        this.service = service;
    }

    @GetMapping
    public List<Transaction> list() {
        return service.findAll();
    }

    @PostMapping
    public Transaction create(@RequestBody Transaction t) {
        return service.save(t);
    }

    @PutMapping("/{id}")
    public Transaction update(@PathVariable Integer id, @RequestBody Transaction t) {
        t.setId(id);
        return service.save(t);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Integer id) {
        service.delete(id);
    }
}
