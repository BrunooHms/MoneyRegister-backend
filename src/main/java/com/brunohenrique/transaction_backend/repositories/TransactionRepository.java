package com.brunohenrique.transaction_backend.repositories;

import  com.brunohenrique.transaction_backend.models.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transaction, Integer>{
}
