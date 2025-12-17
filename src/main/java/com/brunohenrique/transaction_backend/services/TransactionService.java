package com.brunohenrique.transaction_backend.services;

import com.brunohenrique.transaction_backend.models.Transaction;
import com.brunohenrique.transaction_backend.repositories.TransactionRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TransactionService {

    private final TransactionRepository repository;

    public TransactionService(TransactionRepository repository) {
        this.repository = repository;
    }

    public List<Transaction> findAll() {
        return repository.findAll();
    }

    public Transaction findById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    public Transaction save(Transaction t) {
        return repository.save(t);
    }

    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
