package dev.fintrack_Backend.repository;

import dev.fintrack_Backend.entities.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {

}
