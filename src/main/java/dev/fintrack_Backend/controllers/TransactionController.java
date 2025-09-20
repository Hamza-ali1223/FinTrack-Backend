package dev.fintrack_Backend.controllers;


import dev.fintrack_Backend.entities.Transactions;
import dev.fintrack_Backend.services.TransactionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/transactions")
public class TransactionController
{
    public final TransactionService transactionService;


    @Autowired
    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping
    public ResponseEntity<List<Transactions>> getAllTransactions()
    {
        List<Transactions> transactions = transactionService.getAllTransactions();
        if(null==transactions)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(transactions);
    }

    @PostMapping
    public ResponseEntity<Transactions> createTransaction(@RequestBody Transactions transaction)
    {
        if(null!=transaction)
        {
            return ResponseEntity.status(HttpStatus.CREATED).body(transactionService.saveTransaction(transaction));
        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Transactions> getTransactionById(@PathVariable("id") String id)
    {
        if(null!=id)
        {
            Long Id = Long.parseLong(id);
            return ResponseEntity.ok(transactionService.getTransactionById(Id));

        }
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @DeleteMapping("/id")
    public ResponseEntity<String> deleteTransaction(@PathVariable String id)
    {
        if(null!=id)
        {
            Long Id = Long.parseLong(id);
            String result=transactionService.deleteTransactionById(Id);
            if(result.contentEquals("Successfully"))
            {
                return ResponseEntity.ok().build();
            }
            else
            {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
            }
        }

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
    }

    @GetMapping("/{userId}/balance")
    public ResponseEntity getBalance(@PathVariable String userId)
    {
        BigDecimal result=transactionService.transactionRepository.getTotalExpensesByUser(userId);
        if(null==result)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(result);
    }
}
