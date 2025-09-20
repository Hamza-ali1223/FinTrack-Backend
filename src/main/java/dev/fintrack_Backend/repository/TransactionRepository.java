package dev.fintrack_Backend.repository;

import dev.fintrack_Backend.entities.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.math.BigDecimal;
import java.util.List;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {

    // ✅ Return BigDecimal for sum queries
    @Query(value = "SELECT COALESCE(SUM(amount), 0) FROM transactions WHERE user_id = :userId", nativeQuery = true)
    BigDecimal getTotalBalance(@Param("userId") String userId);

    @Query(value = "SELECT COALESCE(SUM(amount), 0) FROM transactions WHERE user_id = :userId AND amount > 0", nativeQuery = true)
    BigDecimal getTotalIncomeByUser(@Param("userId") String userId);

    @Query(value = "SELECT COALESCE(SUM(amount), 0) FROM transactions WHERE user_id = :userId AND amount < 0", nativeQuery = true)
    BigDecimal getTotalExpensesByUser(@Param("userId") String userId);

    // ✅ If you want to get all transactions for a user
    List<Transactions> findByUserId(String userId);
}